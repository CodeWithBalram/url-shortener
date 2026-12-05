package org.example.urlshortener.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="short_url",
uniqueConstraints={
        @UniqueConstraint(
                name="uk_short_code",
                columnNames = "short_code"
        )
        })
public class ShortUrl
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name="original_url",nullable = false,length=2028)
    private String originalUrl;
    @Column(name="short_code",nullable = false,unique = true,length=10)
    private String shortCode;
    @Column(name="created_at",nullable = false)
    private LocalDateTime createdAt;
    @Column(name="expires_at",nullable = false)
    private LocalDateTime expiresAt;
    @Column(name="click_count",nullable=false)
    private Long clickCount=0L;

    public ShortUrl()
    {

    }

    public ShortUrl(String originalUrl,String shortCode)
    {
        this.originalUrl=originalUrl;
        this.shortCode=shortCode;
        /*this.createdAt=LocalDateTime.now();
        this.expiresAt=LocalDateTime.now().plusDays(7);*/

        LocalDateTime now = LocalDateTime.now();

        this.createdAt = now;
        this.expiresAt = now.plusDays(7);
    }
    public Long getId()
    {
        return  id;
    }
    public String getOriginalUrl()
    {
        return originalUrl;
    }
    public String getShortCode()
    {
        return shortCode;
    }

    public LocalDateTime getCreatedAt()
    {
        return createdAt;
    }
    public LocalDateTime getExpiresAt()
    {
        return expiresAt;
    }
    public Long getClickCount(){return clickCount;}
    public void setClickCount(Long clickCount){this.clickCount=clickCount;}

}
