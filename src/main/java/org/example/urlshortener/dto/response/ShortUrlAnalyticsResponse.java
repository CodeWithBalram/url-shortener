package org.example.urlshortener.dto.response;

import java.time.LocalDateTime;

public record ShortUrlAnalyticsResponse(String shortCode,
                                        String originalUrl,
                                        Long clickCount,
                                        LocalDateTime createdAt,
                                        LocalDateTime expiresAt
                                        ) {

}
