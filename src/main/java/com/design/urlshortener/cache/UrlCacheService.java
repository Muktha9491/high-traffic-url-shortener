package com.design.urlshortener.cache;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class UrlCacheService {

    private static final String KEY_PREFIX = "url:";
    private static final Duration TTL = Duration.ofHours(24);

    private final RedisTemplate<String, String> redisTemplate;

    public UrlCacheService(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public String get(String shortCode) {
        return redisTemplate.opsForValue().get(KEY_PREFIX + shortCode);
    }

    public void put(String shortCode, String originalUrl) {
    	
        if (TTL.isNegative() || TTL.isZero()) {
            return;
        }
        redisTemplate.opsForValue()
                .set(KEY_PREFIX + shortCode, originalUrl, TTL);
    }
}
