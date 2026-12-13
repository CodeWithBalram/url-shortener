package org.example.urlshortener.service;

import jakarta.transaction.Transactional;
import org.example.urlshortener.dto.response.CreateShortUrlResponse;
import org.example.urlshortener.dto.response.ShortUrlAnalyticsResponse;
import org.example.urlshortener.entity.ShortUrl;
import org.example.urlshortener.exception.ShortUrlExpiredException;
import org.example.urlshortener.exception.ShortUrlNotFoundException;
import org.example.urlshortener.generator.ShortCodeGenerator;
import org.example.urlshortener.repository.ShortUrlRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ShortUrlService {
    private final ShortUrlRepository repository;
    private final ShortCodeGenerator codeGenerator;
    private final ShortUrlSaveService saveService;
    private final ShortUrlBatchDeleteService shortUrlBatchDeleteService;
    private final RedisService redisService;
    @Value("${app.base-url}")

    private String baseUrl;

    public ShortUrlService(ShortUrlRepository repository,
                           ShortCodeGenerator codeGenerator,
                           ShortUrlSaveService saveService,
                           ShortUrlBatchDeleteService shortUrlBatchDeleteService,
                           RedisService redisService) {

        this.repository = repository;
        this.codeGenerator = codeGenerator;
        this.saveService = saveService;
        this.shortUrlBatchDeleteService=shortUrlBatchDeleteService;
        this.redisService=redisService;
    }

    public CreateShortUrlResponse createShortUrl(String originalUrl) {

        int maxAttempts = 5;

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {

            String code = codeGenerator.generateCode();

            try {
                ShortUrl entity = new ShortUrl(originalUrl, code);

                saveService.save(entity);

                String shortUrl = baseUrl + "/api/urls/" + code;

                return new CreateShortUrlResponse(
                        originalUrl,
                        shortUrl,
                        code
                );

            } catch (DataIntegrityViolationException ex) {

                if (attempt == maxAttempts) {
                    throw new IllegalStateException(
                            "Unable to generate unique short code", ex
                    );
                }
            }
        }

        throw new IllegalStateException("Short code generation failed");
    }

    @Transactional
    public String getOriginalUrl(String code) {
        ShortUrl shortUrl = repository.findByShortCode(code)
                .orElseThrow(() -> new ShortUrlNotFoundException(
                        "Short URL not found for code: " + code
                ));

        // Expiration check yahan add karna hai
        if (shortUrl.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new ShortUrlExpiredException("Short URL has been expired");
        }
        repository.incrementClickCount(code);

        return shortUrl.getOriginalUrl();
    }

    @Scheduled(fixedRate = 60000)
    public void deleteExpiredUrls() {

        LocalDateTime now = LocalDateTime.now();

        while (true) {

            Pageable pageable = PageRequest.of(0, 1000);

            Page<ShortUrl> page =
                    repository.findByExpiresAtBefore(now, pageable);

            if (page.isEmpty()) {
                break;
            }

            shortUrlBatchDeleteService.deleteBatch(page.getContent());
        }
    }

        public ShortUrlAnalyticsResponse getAnalytics(String code) {

            ShortUrl shortUrl = repository.findByShortCode(code)
                    .orElseThrow(() -> new ShortUrlNotFoundException(
                            "Short URL not found for code: " + code
                    ));

            return new ShortUrlAnalyticsResponse(
                    shortUrl.getShortCode(),
                    shortUrl.getOriginalUrl(),
                    shortUrl.getClickCount(),
                    shortUrl.getCreatedAt(),
                    shortUrl.getExpiresAt()
            );
        }


}


