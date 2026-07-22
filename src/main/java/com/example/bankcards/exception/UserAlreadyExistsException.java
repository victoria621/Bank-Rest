package com.example.bankcards.exception;

public class UserAlreadyExistsException extends BaseException {
    public UserAlreadyExistsException(String message) {
        super(message,409);
    }
}
