package com.urlshortener.urlshortenerbackend.service;

import com.urlshortener.urlshortenerbackend.model.UrlMapping;
import com.urlshortener.urlshortenerbackend.repository.UrlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
// import org.springframework.transaction.annotation.Transactional;

import java.net.URI;
import java.time.LocalDateTime;

@Service
public class UrlService {

    @Autowired
    private UrlRepository repo;
    
    private static final String BASE62 =
            "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public boolean isValidUrl(String url){

        try{
            new URI(url);
            return true;
        }catch(Exception e){
            return false;
        }

    }

    public String generateShortCode(Long num){

        if (num == 0) {
            return String.valueOf(BASE62.charAt(0));
        }

        StringBuilder sb=new StringBuilder();

        while(num>0){

            int rem=(int)(num%62);

            sb.append(BASE62.charAt(rem));

            num=num/62;

        }

        return sb.reverse().toString();

    }

    // @Transactional
    public String shortenUrl(String originalUrl){

        if(!isValidUrl(originalUrl)){
            throw new RuntimeException("Invalid URL");
        }


        LocalDateTime now=LocalDateTime.now();
        LocalDateTime expiry=now.plusDays(1);

        UrlMapping mapping=
                new UrlMapping(originalUrl,now,expiry);

        mapping = repo.save(mapping);

        String shortCode = generateShortCode(mapping.getId());
        mapping.setShortCode(shortCode);
        repo.save(mapping);

        return shortCode;
    }

    public UrlMapping getUrl(String code){

        return repo.findByShortCode(code).orElse(null);

    }

}
