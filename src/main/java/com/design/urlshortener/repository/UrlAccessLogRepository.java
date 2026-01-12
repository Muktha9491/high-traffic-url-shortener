package com.design.urlshortener.repository;



import com.design.urlshortener.entity.UrlAccessLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UrlAccessLogRepository
        extends JpaRepository<UrlAccessLog, Long> {
}

