package com.AuthForEcommerce.Authentication.Services;


import com.AuthForEcommerce.Authentication.BuiltInException.UserNotFound;
import com.AuthForEcommerce.Authentication.DTO.AddressResponse;
import com.AuthForEcommerce.Authentication.DTO.CreateAddressRequest;
import com.AuthForEcommerce.Authentication.Models.User;
import com.AuthForEcommerce.Authentication.Models.UserAddress;
import com.AuthForEcommerce.Authentication.Repositories.UserAddressRepository;
import com.AuthForEcommerce.Authentication.Repositories.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
public class UserAddressServiceImpl implements UserAddressService {

    private final UserRepository userRepository;
    private final UserAddressRepository addressRepository;

    public UserAddressServiceImpl(UserRepository userRepository, UserAddressRepository addressRepository) {
        this.userRepository = userRepository;
        this.addressRepository = addressRepository;
    }

    @Override
    @Transactional
    public AddressResponse addAddress(String email, CreateAddressRequest request) throws UserNotFound {

       User user = getUser(email);

        UserAddress address = new UserAddress();

        mapRequestToEntity(request, address);

        address.setUser(user);

        // First address automatically becomes default
        if (!addressRepository.existsByUser_Id(user.getId())
                || request.isDefaultAddress()) {

            addressRepository.clearDefaultAddress(user.getId());
            address.setDefaultAddress(true);
        }

        UserAddress saved = addressRepository.save(address);

        return mapToResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AddressResponse> getAllAddresses(String email) throws UserNotFound {

        User user = getUser(email);

        return addressRepository.findAllByUser_Id(user.getId())
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public AddressResponse getAddressById(
            String email,
            Long addressId) throws UserNotFound {

        User user = getUser(email);

        UserAddress address = getAddress(addressId, user.getId());

        return mapToResponse(address);
    }

    @Override
    public AddressResponse updateAddress(
            String email,
            Long addressId,
            CreateAddressRequest request) throws UserNotFound {

        User user = getUser(email);

        UserAddress address = getAddress(addressId, user.getId());

        mapRequestToEntity(request, address);

        if (request.isDefaultAddress()) {
            addressRepository.clearDefaultAddress(user.getId());
            address.setDefaultAddress(true);
        }

        UserAddress updated = addressRepository.save(address);

        return mapToResponse(updated);
    }

    @Override
    public void deleteAddress(String email, Long addressId) throws UserNotFound {

        User user = getUser(email);

        UserAddress address = getAddress(addressId, user.getId());

        boolean wasDefault = address.isDefaultAddress();

        addressRepository.delete(address);

        // If the default address was deleted,
        // make another address the default.
        if (wasDefault) {
            List<UserAddress> remaining =
                    addressRepository.findAllByUser_Id(user.getId());

            if (!remaining.isEmpty()) {
                UserAddress newDefault = remaining.get(0);
                newDefault.setDefaultAddress(true);
                addressRepository.save(newDefault);
            }
        }
    }

    @Override
    public AddressResponse setDefaultAddress(
            String email,
            Long addressId) throws UserNotFound {

        User user = getUser(email);

        UserAddress address = getAddress(addressId, user.getId());

        addressRepository.clearDefaultAddress(user.getId());

        address.setDefaultAddress(true);

        return mapToResponse(addressRepository.save(address));
    }

    // Find authenticated customer in database
    private User getUser(String email) throws UserNotFound {

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UserNotFound("User not found"));
    }

    // Verify address ownership
    private UserAddress getAddress(
            Long addressId,
            Long userId) {

        return addressRepository
                .findByIdAndUser_Id(addressId, userId)
                .orElseThrow(() ->
                        new RuntimeException("Address not found"));
    }

    // Map request DTO to entity
    private void mapRequestToEntity(
            CreateAddressRequest request,
            UserAddress address) {

        address.setFullName(request.getFullName());
        address.setPhoneNumber(request.getPhoneNumber());
        address.setHouseNumber(request.getHouseNumber());
        address.setStreet(request.getStreet());
        address.setArea(request.getArea());
        address.setLandmark(request.getLandmark());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setPostalCode(request.getPostalCode());
        address.setCountry(request.getCountry());
        address.setAddressType(request.getAddressType());
    }

    // Map entity to response DTO
    private AddressResponse mapToResponse(UserAddress address) {

        return AddressResponse.builder()
                .id(address.getId())
                .fullName(address.getFullName())
                .phoneNumber(address.getPhoneNumber())
                .houseNumber(address.getHouseNumber())
                .street(address.getStreet())
                .area(address.getArea())
                .landmark(address.getLandmark())
                .city(address.getCity())
                .state(address.getState())
                .postalCode(address.getPostalCode())
                .country(address.getCountry())
                .addressType(address.getAddressType())
                .defaultAddress(address.isDefaultAddress())
                .build();
    }
}

