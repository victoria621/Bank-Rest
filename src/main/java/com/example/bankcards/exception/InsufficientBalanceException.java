package com.example.bankcards.exception;

public class InsufficientBalanceException extends BaseException {
    public InsufficientBalanceException(String message) {
        super(message,400);
    }
}
