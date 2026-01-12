package com.design.urlshortener.util;


import jakarta.servlet.http.HttpServletRequest;

public class ClientIpUtil {

    public static String getClientIp(HttpServletRequest request) {

        String forwarded = request.getHeader("X-Forwarded-For");
        if (forwarded != null && !forwarded.isEmpty()) {
            return forwarded.split(",")[0];
        }

        return request.getRemoteAddr();
    }
}
