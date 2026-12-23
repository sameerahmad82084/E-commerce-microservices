package com.AuthForEcommerce.Authentication.DTO;

import com.AuthForEcommerce.Authentication.Models.Roles;
import com.AuthForEcommerce.Authentication.Models.SessionStatus;
import com.AuthForEcommerce.Authentication.Models.User;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserDto {
    private String email;
    private List<String> role;
    private String name;
    private SessionStatus sessionStatus;
    public static UserDto from(User user){
        UserDto userDto=new UserDto();
        userDto.setName(user.getName());
        userDto.setEmail(user.getEmail());
        return userDto;
    }
}
