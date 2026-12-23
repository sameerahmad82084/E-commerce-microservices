package com.AuthForEcommerce.Authentication.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignUpDto {
    private String email;
    private String passWord;
    private String name;
}
