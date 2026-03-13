package com.urlshortener.urlshortenerbackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class UrlshortenerbackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(UrlshortenerbackendApplication.class, args);
    }

}
