package com.example.bankcards.exception;

public class UnauthorizedAccessException extends BaseException {
    public UnauthorizedAccessException(String message) {
        super(message,403);
    }
}
