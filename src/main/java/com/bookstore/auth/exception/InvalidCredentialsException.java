package com.bookstore.auth.exception;

//Exception for invalid login
public class InvalidCredentialsException extends RuntimeException {
 public InvalidCredentialsException(String message) {
     super(message);
 }
}