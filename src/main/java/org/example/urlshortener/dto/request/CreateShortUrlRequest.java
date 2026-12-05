package org.example.urlshortener.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateShortUrlRequest(@NotBlank(message = "Original URL cannot be blank")
                                    @Size(max=2048,message ="maximum length of url should not more than 20248" )
                                    String originalUrl)
{
}
