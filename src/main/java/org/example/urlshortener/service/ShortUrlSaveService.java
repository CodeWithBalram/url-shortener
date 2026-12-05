package org.example.urlshortener.service;

import jakarta.transaction.Transactional;
import org.example.urlshortener.entity.ShortUrl;
import org.example.urlshortener.repository.ShortUrlRepository;
import org.springframework.stereotype.Service;

@Service
public class ShortUrlSaveService {

    private final ShortUrlRepository repository;

    public ShortUrlSaveService(ShortUrlRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ShortUrl save(ShortUrl shortUrl) {
        return repository.saveAndFlush(shortUrl);
    }
}
