package com.AuthForEcommerce.Authentication.BuiltInException;

public class UserAlreadyExist extends Exception {
    public UserAlreadyExist(String message){
        super(message);
    }
}
