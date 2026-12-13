package org.example.urlshortener.service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.concurrent.TimeUnit;

@Service
public class RedisService
{
    private final RedisTemplate<String,String> redisTemplate;

    public RedisService(RedisTemplate<String,String> redisTemplate)
    {
        this.redisTemplate=redisTemplate;
    }

    public void saveData(String key, String value) {
        redisTemplate.opsForValue().set(key, value);
    }
    public String getData(String key) {
        return redisTemplate.opsForValue().get(key);
    }


    public void saveDataWithTTL(String key, String value) {
        redisTemplate.opsForValue()
                .set(key, value, 60, TimeUnit.SECONDS);
    }
    public void deleteData(String key) {
        redisTemplate.delete(key);
    }

    public void saveData(String key, String value, long ttl) {
        redisTemplate.opsForValue()
                .set(key, value, ttl, TimeUnit.SECONDS);
    }

    // Rate Limiting: Atomic Counter with TTL
    public Long incrementWithWindow(String key, long ttl)
    {
        String script =
                "local count = redis.call('INCR', KEYS[1]) " +
                        "if count == 1 then " +
                        "redis.call('EXPIRE', KEYS[1], ARGV[1]) " +
                        "end " +
                        "return count";

        DefaultRedisScript<Long> redisScript =
                new DefaultRedisScript<>();

        redisScript.setScriptText(script);
        redisScript.setResultType(Long.class);

        return redisTemplate.execute(
                redisScript,
                Collections.singletonList(key),
                String.valueOf(ttl)
        );
    }


}
