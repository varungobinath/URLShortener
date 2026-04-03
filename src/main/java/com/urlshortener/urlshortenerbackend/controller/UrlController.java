package com.urlshortener.urlshortenerbackend.controller;

import com.urlshortener.urlshortenerbackend.model.UrlMapping;
import com.urlshortener.urlshortenerbackend.repository.UrlRepository;
import com.urlshortener.urlshortenerbackend.service.UrlService;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;

@RestController
public class UrlController {

    @Autowired
    private UrlService service;

    @Autowired
    private UrlRepository repo;

    @PostMapping("/shorten")
    public ResponseEntity<?> shorten(@RequestBody Map<String,String> request) throws URISyntaxException{

        String url=request.get("url");

        try{
            URI uri = new URI(url);
            if (uri.getScheme() == null || uri.getHost() == null) {
                throw new URISyntaxException(url, "Missing scheme or host");
            }
        }catch(URISyntaxException e){
            throw new URISyntaxException(url, "Invalid URL: "+ e.getReason());
        }

        String code=service.shortenUrl(url);

        Map<String,Object> response=new HashMap<>();

       response.put("shortUrl","http://localhost:8080/r/"+code);
        // response.put("shortUrl","http://192.168.0.6:8080/r/"+code);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/r/{code}")
    public void redirect(@PathVariable String code,
                         HttpServletResponse response) throws Exception{

        UrlMapping mapping=service.getUrl(code);

        if(mapping==null){
            response.sendError(404);
            return;
        }

        mapping.setClickCount(mapping.getClickCount()+1);

        repo.save(mapping);

        response.sendRedirect(mapping.getOriginalUrl(),302,true);

    }

    // Analytics API
    @GetMapping("/stats/{code}")
    public ResponseEntity<?> getStats(@PathVariable String code){

        UrlMapping mapping=service.getUrl(code.trim());

        Map<String,Object> result=new HashMap<>();

        if(mapping==null){
            result.put("error","URL not found");
            return ResponseEntity.status(404).body(result);
        }

        result.put("originalUrl",mapping.getOriginalUrl());
        result.put("shortCode",mapping.getShortCode());
        result.put("clickCount",mapping.getClickCount());
        result.put("createdAt",mapping.getCreatedAt());
        result.put("expiryTime",mapping.getExpiryTime());

        return ResponseEntity.ok(result);

    }

}