package org.example.urlshortener.service;

import org.springframework.stereotype.Service;

@Service
public class RateLimitService
{
    private final RedisService redisService;

    private static final int MAX_REQUESTS = 5;
    private static final long WINDOW_SECONDS = 60;

    public RateLimitService(RedisService redisService)
    {
        this.redisService = redisService;
    }

    public boolean isAllowed(String ipAddress)
    {
        String key = "rate_limit:" + ipAddress;

        Long requestCount = redisService.incrementWithWindow(
                key,
                WINDOW_SECONDS
        );



        return requestCount != null && requestCount <= MAX_REQUESTS;
    }

}
