package com.bookstore.auth.exception;

//Exception for already existing username
public class UsernameAlreadyExistsException extends RuntimeException {
    public UsernameAlreadyExistsException(String message) {
        super(message);
    }
}