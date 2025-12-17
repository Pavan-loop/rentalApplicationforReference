package com.example.RentalManagementApi.errorHandling;

public class UserAlreadyExitsException extends RuntimeException{
    public UserAlreadyExitsException(String message) {
        super("User with email : " + message + " already exits");
    }
}
