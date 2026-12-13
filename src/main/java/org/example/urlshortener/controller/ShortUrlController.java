package org.example.urlshortener.controller;

import jakarta.validation.Valid;
import org.example.urlshortener.dto.request.CreateShortUrlRequest;
import org.example.urlshortener.dto.response.CreateShortUrlResponse;
import org.example.urlshortener.dto.response.ShortUrlAnalyticsResponse;
import org.example.urlshortener.service.ShortUrlService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/urls")
public class ShortUrlController
{

    private final ShortUrlService service;
    public ShortUrlController(ShortUrlService service)
    {
        this.service=service;
    }
    @PostMapping("/shorten")
    public ResponseEntity<CreateShortUrlResponse>shorten(@Valid@RequestBody CreateShortUrlRequest request)
    {
        CreateShortUrlResponse response=service.createShortUrl(request.originalUrl());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }
    @GetMapping("/{code}")
    public ResponseEntity<Void> redirect(@PathVariable String code)
    {
        String originalUrl= service.getOriginalUrl(code);
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(originalUrl))
                .build();
    }
    @GetMapping("/{code}/analytics")
    public ShortUrlAnalyticsResponse getAnalytics(@PathVariable String code)
    {
        return service.getAnalytics(code);
    }




}
