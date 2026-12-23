package com.AuthForEcommerce.Authentication.SpringSecurity.Models;

import com.AuthForEcommerce.Authentication.Models.Roles;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;

@JsonDeserialize
@NoArgsConstructor
public class CustomGrantedAuthority implements GrantedAuthority {
    private String authority;
    public CustomGrantedAuthority(Roles role){
        this.authority=role.getRoleName();
    }

    @Override
    public String getAuthority() {
        return authority;
    }
}
