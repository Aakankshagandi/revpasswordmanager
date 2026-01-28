package com.rev.passwordmanager;

import java.util.Random;

public class OtpService {
    private static String otp;

    public static String generate() {
        otp = String.valueOf(100000 + new Random().nextInt(900000));
        System.out.println("OTP (for demo): " + otp);
        return otp;
    }

    public static boolean verify(String input) {
        return otp != null && otp.equals(input);
    }
}

