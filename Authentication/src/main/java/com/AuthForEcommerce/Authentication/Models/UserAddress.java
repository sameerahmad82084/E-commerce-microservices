package com.AuthForEcommerce.Authentication.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class UserAddress extends BaseModel{
    @ManyToOne
    private User user;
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
    private String addressType; // HOME, OFFICE, OTHER
    private boolean defaultAddress;
}
