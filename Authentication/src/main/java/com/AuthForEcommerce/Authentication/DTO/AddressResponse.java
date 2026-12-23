package com.AuthForEcommerce.Authentication.DTO;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@Builder
public class AddressResponse {
    private Long id;
    private String fullName;
    private String phoneNumber;
    private String houseNumber;
    private String street;
    private String area;
    private String landmark;
    private String city;
    private String state;
    private String postalCode;
    private String country;
    private String addressType;
    private boolean defaultAddress;
}
