package com.example.bankcards.exception;

public class CardNotFoundException extends BaseException {
    public CardNotFoundException(String message) {
        super(message,404);
    }
}
