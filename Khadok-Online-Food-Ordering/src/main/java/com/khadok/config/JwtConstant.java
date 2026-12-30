package com.khadok.config;

public class JwtConstant {
    public static final String SECRET_KEY = requiredSecret();
    public  static final String JWT_HEADER="Authorization";

    private static String requiredSecret() {
        String secret = System.getenv("JWT_SECRET");
        if (secret == null || secret.getBytes().length < 32) {
            throw new IllegalStateException("Set the JWT_SECRET environment variable to at least 32 characters");
        }
        return secret;
    }
}
