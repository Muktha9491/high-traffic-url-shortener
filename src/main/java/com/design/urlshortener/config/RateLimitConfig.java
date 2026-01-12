package com.design.urlshortener.config;

public class RateLimitConfig {

    public static final int MAX_REQUESTS = 100;
    public static final int WINDOW_SECONDS = 60;

    private RateLimitConfig() {}
}
