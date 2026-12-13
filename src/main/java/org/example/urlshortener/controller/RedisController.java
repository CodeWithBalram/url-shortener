package org.example.urlshortener.controller;

import org.example.urlshortener.service.RedisService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/redis")
public class RedisController
{
    private final RedisService redisService;
    RedisController(RedisService redisService)
    {
        this.redisService=redisService;
    }
    @PostMapping("/save")
    public String save()
    {
        redisService.saveData("3pMoAg", "https://youtube.com");
        return "Saved data in redis";
    }
    @GetMapping("/get")
    public String get()
    {
        return redisService.getData("3pMoAg");
    }
    @PostMapping("/save-ttl")
    public String saveWithTTL() {
        redisService.saveDataWithTTL(
                "ttl-test",
                "Hello Redis"
        );

        return "Data saved with TTL!";
    }
}
