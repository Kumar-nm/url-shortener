package com.kumar.url_shortener.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kumar.url_shortener.entity.UrlMapping;

import java.util.Optional;

public interface UrlMappingRepository extends JpaRepository<UrlMapping, Long> {
	
	
	

	Optional<UrlMapping> findByShortCode(String shortCode);

}