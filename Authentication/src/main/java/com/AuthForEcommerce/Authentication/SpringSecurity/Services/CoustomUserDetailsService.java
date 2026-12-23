package com.AuthForEcommerce.Authentication.SpringSecurity.Services;

import com.AuthForEcommerce.Authentication.Models.User;
import com.AuthForEcommerce.Authentication.Repositories.UserRepository;

import com.AuthForEcommerce.Authentication.SpringSecurity.Models.CoustomUserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class CoustomUserDetailsService implements UserDetailsService {
    private UserRepository userRepository;
    @Autowired
    public CoustomUserDetailsService(UserRepository userRepository){
        this.userRepository=userRepository;
    }
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User>user=userRepository.findByEmail(username);
        if(user.isEmpty()){
            throw new UsernameNotFoundException("User not valid with "+username);
        }
        return new CoustomUserDetails(user.get());
    }
}
