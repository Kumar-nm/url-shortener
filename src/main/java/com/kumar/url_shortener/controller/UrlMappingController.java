package com.kumar.url_shortener.controller;

import org.springframework.web.bind.annotation.*;

import com.kumar.url_shortener.dto.UrlRequest;
import com.kumar.url_shortener.entity.UrlMapping;
import com.kumar.url_shortener.service.UrlMappingService;



import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;


@RestController
@RequestMapping("/api/urls")
public class UrlMappingController {

    private final UrlMappingService service;

    public UrlMappingController(UrlMappingService service) {
        this.service = service;
    }

    @PostMapping
    public UrlMapping createShortUrl(
            @RequestBody UrlRequest request) {

        return service.createShortUrl(
                request.getOriginalUrl());
    }
    
    
    
    
    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirect(
            @PathVariable String shortCode) {

        UrlMapping mapping =
                service.getByShortCode(shortCode);

        return ResponseEntity
                .status(302)
                .header(
                        HttpHeaders.LOCATION,
                        mapping.getOriginalUrl())
                .build();
    }
    
    
    
    
    
    
    
    
    
    
    
    
}