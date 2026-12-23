package com.AuthForEcommerce.Authentication.DTO;

import com.AuthForEcommerce.Authentication.Models.Roles;
import com.AuthForEcommerce.Authentication.Models.SessionStatus;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserResponseDto {
    private String name;
    private List<Roles> role;
    private SessionStatus sessionStatus;
}
