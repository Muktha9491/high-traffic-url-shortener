package com.design.urlshortener.controller;


import com.design.urlshortener.exception.RateLimitExceededException;
import com.design.urlshortener.rate.RateLimitService;
import com.design.urlshortener.service.AnalyticsService;
import com.design.urlshortener.service.ShortUrlService;
import com.design.urlshortener.util.ClientIpUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
public class RedirectController {

    private final ShortUrlService service;
    private final RateLimitService rateLimitService;
    private final AnalyticsService analyticsService;


    public RedirectController(AnalyticsService analyticsService,ShortUrlService service,RateLimitService rateLimitService) {
        this.service = service;
        this.rateLimitService = rateLimitService;
        this.analyticsService=analyticsService;
    }

    @GetMapping("/{shortCode}")
    public void redirect(
            @PathVariable String shortCode,
            HttpServletRequest request,
            HttpServletResponse response) throws IOException {

        String clientIp = ClientIpUtil.getClientIp(request);

        if (!rateLimitService.isAllowed(clientIp)) {
            throw new RateLimitExceededException("Too many requests");
        }

        String originalUrl = service.getOriginalUrl(shortCode);
        
        // 🔥 ASYNC analytics (non-blocking)
        analyticsService.logAccess(
                shortCode,
                clientIp,
                request.getHeader("User-Agent")
        );
        
        response.sendRedirect(originalUrl);
    }
}
