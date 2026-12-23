package com.AuthForEcommerce.Authentication.Controller;


import com.AuthForEcommerce.Authentication.BuiltInException.UserNotFound;
import com.AuthForEcommerce.Authentication.DTO.AddressResponse;
import com.AuthForEcommerce.Authentication.DTO.CreateAddressRequest;
import com.AuthForEcommerce.Authentication.Services.UserAddressService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("users/addresses")
public class UserAddressController {

    private final UserAddressService addressService;

    public UserAddressController(UserAddressService addressService) {
        this.addressService = addressService;
    }

    // 1. Add new address
    @PostMapping("/CreateAddress")
    public ResponseEntity<AddressResponse> addAddress(
             @RequestBody CreateAddressRequest request,
            Authentication authentication) throws UserNotFound {

        String email = authentication.getName();

        AddressResponse response =
                addressService.addAddress(email, request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    // 2. Get all addresses of logged-in user
    @GetMapping("getAddresses")
    public ResponseEntity<List<AddressResponse>> getAllAddresses(
            Authentication authentication) throws UserNotFound {

        String email = authentication.getName();

        return ResponseEntity.ok(
                addressService.getAllAddresses(email)
        );
    }

    // 3. Get a particular address
    @GetMapping("getAddressById/{addressId}")
    public ResponseEntity<AddressResponse> getAddressById(
            @PathVariable Long addressId,
            Authentication authentication) throws UserNotFound {

        String email = authentication.getName();

        return ResponseEntity.ok(
                addressService.getAddressById(email, addressId)
        );
    }

    // 4. Update address
    @PutMapping("/{addressId}")
    public ResponseEntity<AddressResponse> updateAddress(
            @PathVariable Long addressId,
             @RequestBody CreateAddressRequest request,
            Authentication authentication) throws UserNotFound {

        String email = authentication.getName();

        return ResponseEntity.ok(
                addressService.updateAddress(
                        email, addressId, request
                )
        );
    }

    // 5. Delete address
    @DeleteMapping("/{addressId}")
    public ResponseEntity<Void> deleteAddress(
            @PathVariable Long addressId,
            Authentication authentication) throws UserNotFound {

        String email = authentication.getName();

        addressService.deleteAddress(email, addressId);

        return ResponseEntity.noContent().build();
    }

    // 6. Set default address
    @PatchMapping("/{addressId}/default")
    public ResponseEntity<AddressResponse> setDefaultAddress(
            @PathVariable Long addressId,
            Authentication authentication) throws UserNotFound {

        String email = authentication.getName();

        return ResponseEntity.ok(
                addressService.setDefaultAddress(email, addressId)
        );
    }
}

