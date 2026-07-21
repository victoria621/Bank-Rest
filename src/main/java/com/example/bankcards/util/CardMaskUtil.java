package com.example.bankcards.util;

import org.springframework.stereotype.Component;

@Component
public class CardMaskUtil {
    public static String maskCardNumber(String encryptedCardNumber) {
        if (encryptedCardNumber == null || encryptedCardNumber.length() < 16) {
            return "**** **** **** ****";
        }
        String last4 = encryptedCardNumber.substring(encryptedCardNumber.length() - 4);
        return "**** **** **** " + last4;
    }
}
