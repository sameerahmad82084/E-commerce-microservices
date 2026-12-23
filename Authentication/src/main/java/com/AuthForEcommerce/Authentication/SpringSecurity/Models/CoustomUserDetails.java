package com.AuthForEcommerce.Authentication.SpringSecurity.Models;

import com.AuthForEcommerce.Authentication.Models.Roles;
import com.AuthForEcommerce.Authentication.Models.User;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;


import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
@JsonDeserialize
@NoArgsConstructor
public class CoustomUserDetails implements UserDetails {
    private List<CustomGrantedAuthority> authorities;
    private String password;
    private String username;
    private boolean accountNonExpired;
    private boolean accountNonLocked;
    private boolean credentialsNonExpired;
    private boolean enabled;
    public CoustomUserDetails(User user){
        this.accountNonExpired=true;
        this.enabled=true;
        this.credentialsNonExpired=true;
        this.password=user.getPassWord();
        this.username=user.getEmail();
        this.authorities=new ArrayList<>();
        this.accountNonLocked=true;

        for(Roles role:user.getRole()){
            authorities.add(new CustomGrantedAuthority(role));
        }

    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        return authorities;
    }

    @Override
    public String getPassword() {

        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return accountNonExpired;
    }

    @Override
    public boolean isAccountNonLocked() {
        return accountNonLocked;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return credentialsNonExpired;
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }
}
