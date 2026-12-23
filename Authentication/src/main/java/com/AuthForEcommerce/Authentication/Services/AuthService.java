package com.AuthForEcommerce.Authentication.Services;

import java.util.*;

import com.AuthForEcommerce.Authentication.BuiltInException.UserAlreadyExist;
import com.AuthForEcommerce.Authentication.BuiltInException.UserNotFound;
import com.AuthForEcommerce.Authentication.DTO.UserDto;
import com.AuthForEcommerce.Authentication.Models.Roles;
import com.AuthForEcommerce.Authentication.Models.Session;
import com.AuthForEcommerce.Authentication.Models.SessionStatus;
import com.AuthForEcommerce.Authentication.Models.User;
import com.AuthForEcommerce.Authentication.Repositories.AuthRepository;
import com.AuthForEcommerce.Authentication.Repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.MultiValueMapAdapter;

@Service
public class AuthService {
    private PasswordEncoder bCryptPasswordEncoder;
    private UserRepository userRepository;
    private AuthRepository authRepository;
    @Autowired
    public AuthService(UserRepository userRepository, AuthRepository authRepository, PasswordEncoder passwordEncoder){
        this.bCryptPasswordEncoder=passwordEncoder;
        this.userRepository=userRepository;
        this.authRepository=authRepository;
    }
    public ResponseEntity<UserDto> loginUser(String email, String pass) throws UserNotFound {
        bCryptPasswordEncoder=new BCryptPasswordEncoder();
        Optional<User> user=userRepository.findByEmail(email);
        if(user.isEmpty()){
            throw new UserNotFound("User not found with Email"+email);

        }
        if(!bCryptPasswordEncoder.matches(pass,user.get().getPassWord())){
            throw new UserNotFound("Invalid password");
        }

        String token= RandomStringGenerator.get();
        UserDto userDto=UserDto.from(user.get());
        MultiValueMapAdapter<String,String> header=new MultiValueMapAdapter<>(new HashMap<>());
        header.add("TOKEN",token);
        ResponseEntity<UserDto>response=new ResponseEntity<>(
                userDto,header, HttpStatus.OK);
        Session session=new Session();
        session.setUser(user.get());
        session.setSessionStatus(SessionStatus.ACTIVE);
        //session.setExpiringDate(LocalDate.of(20226,6,12));
        session.setToken(token);
        authRepository.save(session);
        return response;
    }
    public UserDto signUpUser(String name ,String pass,String email) throws UserAlreadyExist {
        Optional<User> user=userRepository.findByEmail(email);
        if(user.isPresent()){
            throw new UserAlreadyExist("Already User Exist with"+email);
        }
        User newUser=new User();
        newUser.setEmail(email);
        newUser.setName(name);
        newUser.setPassWord(bCryptPasswordEncoder.encode(pass));
        UserDto saveUser=UserDto.from(userRepository.save(newUser));
        return saveUser;
    }
    public UserDto validateToken(Long id, String token){
        Optional<Session>session=authRepository.findByTokenAndUser_id(token,id);
        UserDto user=new UserDto();
        if(session.isEmpty()){
            user.setSessionStatus(SessionStatus.EXPIRED);
            return user;
        }
        if(!session.get().getSessionStatus().equals(SessionStatus.ACTIVE)){
            user.setSessionStatus(SessionStatus.EXPIRED);
            return user;
        }
        Optional<User> users=userRepository.findById(id);
        user.setName(users.get().getName());
        user=UserDto.from(users.get());
        List<Roles> role=users.get().getRole();
        List<String> roles=new ArrayList<>();
        for(Roles r:role){
            roles.add(r.getRoleName());
        }

        user=UserDto.from(users.get());
        user.setRole(roles);

                user.setSessionStatus(SessionStatus.ACTIVE);
       return user;
    }
}
