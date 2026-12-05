package org.example.urlshortener.service;

import jakarta.transaction.Transactional;
import org.example.urlshortener.entity.ShortUrl;
import org.example.urlshortener.repository.ShortUrlRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShortUrlBatchDeleteService
{
    private final ShortUrlRepository repository;
    public ShortUrlBatchDeleteService(ShortUrlRepository repository)
    {
        this.repository=repository;
    }
    @Transactional
    public void deleteBatch(List<ShortUrl> urls)
    {
        repository.deleteAll(urls);
    }
}
