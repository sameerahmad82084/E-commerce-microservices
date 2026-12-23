package com.AuthForEcommerce.Authentication.BuiltInException;

public class UserNotFound extends Exception{
    public UserNotFound(String message){
        super(message);
    }
}
