package com.example.workshop.repair;

import java.security.SecureRandom;
import java.util.stream.Collectors;

final class PickupCode {

    // without 0, O, 1, I and L: they are easy to mix up on paper
    private static final String LETTERS = "ABCDEFGHJKMNPQRSTUVWXYZ23456789";
    private static final SecureRandom RANDOM = new SecureRandom();

    private PickupCode() { }

    static String create() {
        return RANDOM.ints(10, 0, LETTERS.length())
                .mapToObj(i -> String.valueOf(LETTERS.charAt(i)))
                .collect(Collectors.joining());
    }
}
