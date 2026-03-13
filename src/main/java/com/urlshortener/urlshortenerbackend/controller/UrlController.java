package com.urlshortener.urlshortenerbackend.controller;

import com.urlshortener.urlshortenerbackend.model.UrlMapping;
import com.urlshortener.urlshortenerbackend.repository.UrlRepository;
import com.urlshortener.urlshortenerbackend.service.UrlService;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
public class UrlController {

    @Autowired
    private UrlService service;

    @Autowired
    private UrlRepository repo;

    @PostMapping("/shorten")
    public Map<String,Object> shorten(@RequestBody Map<String,String> request){

        String url=request.get("url");

        String code=service.shortenUrl(url);

        Map<String,Object> response=new HashMap<>();

//        response.put("shortUrl","http://localhost:8080/r/"+code);
        response.put("shortUrl","http://192.168.0.6:8080/r/"+code);
        return response;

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

        response.sendRedirect(mapping.getOriginalUrl());

    }

    // Analytics API
    @GetMapping("/stats/{code}")
    public Map<String,Object> getStats(@PathVariable String code){

        UrlMapping mapping=service.getUrl(code);

        Map<String,Object> result=new HashMap<>();

        if(mapping==null){
            result.put("error","URL not found");
            return result;
        }

        result.put("originalUrl",mapping.getOriginalUrl());
        result.put("shortCode",mapping.getShortCode());
        result.put("clickCount",mapping.getClickCount());
        result.put("createdAt",mapping.getCreatedAt());
        result.put("expiryTime",mapping.getExpiryTime());

        return result;

    }

}