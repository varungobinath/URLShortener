package com.urlshortener.urlshortenerbackend.scheduler;

import com.urlshortener.urlshortenerbackend.repository.UrlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class UrlCleanupScheduler {

    @Autowired
    private UrlRepository repo;

    @Scheduled(cron="0 0 * * * *")
    public void deleteExpiredUrls(){

        repo.findAll().forEach(url->{

            if(url.getExpiryTime().isBefore(LocalDateTime.now())){
                repo.delete(url);
            }

        });

    }

}