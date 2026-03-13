package com.urlshortener.urlshortenerbackend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class UrlMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 2048)
    private String originalUrl;

    @Column(unique = true)
    private String shortCode;

    private int clickCount;

    private LocalDateTime createdAt;

    private LocalDateTime expiryTime;

    public UrlMapping() {}

    public UrlMapping(String originalUrl,
                      LocalDateTime createdAt,LocalDateTime expiryTime){

        this.originalUrl=originalUrl;
        this.createdAt=createdAt;
        this.expiryTime=expiryTime;
        this.clickCount=0;

    }

    public UrlMapping(String originalUrl,String shortCode,
                      LocalDateTime createdAt,LocalDateTime expiryTime){

        this.originalUrl=originalUrl;
        this.shortCode=shortCode;
        this.createdAt=createdAt;
        this.expiryTime=expiryTime;
        this.clickCount=0;

    }

    public Long getId(){ return id; }

    public String getOriginalUrl(){ return originalUrl; }

    public String getShortCode(){ return shortCode; }

    public void setShortCode(String shortCode) { this.shortCode = shortCode; }

    public int getClickCount(){ return clickCount; }

    public LocalDateTime getCreatedAt(){ return createdAt; }

    public LocalDateTime getExpiryTime(){ return expiryTime; }

    public void setClickCount(int clickCount){ this.clickCount=clickCount; }

}
