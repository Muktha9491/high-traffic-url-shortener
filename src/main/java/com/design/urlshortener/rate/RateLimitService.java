package com.design.urlshortener.rate;



import com.design.urlshortener.config.RateLimitConfig;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class RateLimitService {

    private final RedisTemplate<String, String> redisTemplate;

    public RateLimitService(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public boolean isAllowed(String clientIp) {

        String key = "rate:" + clientIp;

        Long count = redisTemplate.opsForValue().increment(key);

        if (count != null && count == 1) {
            // first request → set expiry
            redisTemplate.expire(
                    key,
                    Duration.ofSeconds(RateLimitConfig.WINDOW_SECONDS)
            );
        }

        return count != null && count <= RateLimitConfig.MAX_REQUESTS;
    }
}
