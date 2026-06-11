package com.kumar.url_shortener.service;

import com.kumar.url_shortener.util.Base62Encoder;

import java.time.LocalDateTime;


import org.springframework.stereotype.Service;

import com.kumar.url_shortener.entity.UrlMapping;
import com.kumar.url_shortener.repository.UrlMappingRepository;

@Service
public class UrlMappingService {

    private final UrlMappingRepository repository;

    public UrlMappingService(UrlMappingRepository repository) {
        this.repository = repository;
    }

    public UrlMapping createShortUrl(String originalUrl) {

        UrlMapping mapping = new UrlMapping();

        mapping.setOriginalUrl(originalUrl);

        mapping.setClickCount(0L);

        mapping.setCreatedAt(LocalDateTime.now());

        mapping = repository.save(mapping);

        String shortCode =
                Base62Encoder.encode(mapping.getId());

        mapping.setShortCode(shortCode);

        return repository.save(mapping);
    }
    
    public UrlMapping getByShortCode(String shortCode) {

        UrlMapping mapping =
                repository
                        .findByShortCode(shortCode)
                        .orElseThrow(() ->
                                new RuntimeException("URL not found"));

        mapping.setClickCount(
                mapping.getClickCount() + 1);

        mapping.setLastAccessedAt(
                LocalDateTime.now());

        repository.save(mapping);

        return mapping;
    }    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}