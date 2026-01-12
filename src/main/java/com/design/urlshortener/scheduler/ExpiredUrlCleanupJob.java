package com.design.urlshortener.scheduler;




import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.design.urlshortener.repository.shorturlrepository;

import java.time.LocalDateTime;

@Component
public class ExpiredUrlCleanupJob {

    private final shorturlrepository repository;

    public ExpiredUrlCleanupJob(shorturlrepository repository) {
        this.repository = repository;
    }

    @Scheduled(fixedDelay = 3600000) // every 1 hour
    public void cleanupExpiredUrls() {
        repository.deleteExpired(LocalDateTime.now());
    }
}
