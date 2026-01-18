package com.design.urlshortener.scheduler;




import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.design.urlshortener.repository.shorturlrepository;

import java.time.LocalDateTime;

@Component
public class ExpiredUrlCleanupJob {

    private final shorturlrepository repository;

    public ExpiredUrlCleanupJob(shorturlrepository repository) {
        this.repository = repository;
    }

    @Transactional
    @Scheduled(fixedDelay = 3600000) // every 1 hour
    public void cleanupExpiredUrls() {
        repository.deleteExpired(LocalDateTime.now());
    }
}
