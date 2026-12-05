package org.example.urlshortener.dto.response;

import jakarta.validation.constraints.NotBlank;

public record CreateShortUrlResponse(
        String originalUrl,
        String shortUrl,
        String shortCode
        ) {


}
