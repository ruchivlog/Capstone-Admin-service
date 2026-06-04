package com.capstone.adminservice.exception;

public class AdminAlreadyExistsException extends RuntimeException {

    public AdminAlreadyExistsException(String message) {
        super(message);
    }
}