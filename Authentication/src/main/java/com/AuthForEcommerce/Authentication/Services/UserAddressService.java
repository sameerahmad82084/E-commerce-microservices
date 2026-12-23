package com.AuthForEcommerce.Authentication.Services;


import com.AuthForEcommerce.Authentication.BuiltInException.UserNotFound;
import com.AuthForEcommerce.Authentication.DTO.AddressResponse;
import com.AuthForEcommerce.Authentication.DTO.CreateAddressRequest;

import java.util.List;

public interface UserAddressService {

    AddressResponse addAddress(
            String email,
            CreateAddressRequest request
    ) throws UserNotFound;

    List<AddressResponse> getAllAddresses(String email) throws UserNotFound;

    AddressResponse getAddressById(
            String email,
            Long addressId
    ) throws UserNotFound;

    AddressResponse updateAddress(
            String email,
            Long addressId,
           CreateAddressRequest request
    ) throws UserNotFound;

    void deleteAddress(String email, Long addressId) throws UserNotFound;

    AddressResponse setDefaultAddress(
            String email,
            Long addressId
    ) throws UserNotFound;
}

