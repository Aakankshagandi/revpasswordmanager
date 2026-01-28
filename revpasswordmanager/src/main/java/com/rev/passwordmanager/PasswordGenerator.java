package com.rev.passwordmanager;

import java.util.Random;

public class PasswordGenerator {
    public static String generate(int length, boolean letters, boolean numbers, boolean symbols) {
        String alpha = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        String nums = "0123456789";
        String sym = "!@#$%^&*";

        String chars = "";
        if (letters) chars += alpha;
        if (numbers) chars += nums;
        if (symbols) chars += sym;

        Random r = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++)
            sb.append(chars.charAt(r.nextInt(chars.length())));

        return sb.toString();
    }
}