package com.design.urlshortener.service;


import com.design.urlshortener.entity.UrlAccessLog;
import com.design.urlshortener.repository.UrlAccessLogRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class AnalyticsService {

    private final UrlAccessLogRepository repository;

    public AnalyticsService(UrlAccessLogRepository repository) {
        this.repository = repository;
    }

    @Async
    public void logAccess(String shortCode,
                          String ipAddress,
                          String userAgent) {

        UrlAccessLog log = new UrlAccessLog();
        log.setShortCode(shortCode);
        log.setIpAddress(ipAddress);
        log.setUserAgent(userAgent);

        repository.save(log);
    }
}

