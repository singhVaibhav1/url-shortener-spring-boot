// src/main/java/com/example/urlshortener/UrlMappingRepository.java
package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UrlMappingRepository extends JpaRepository<UrlMapping, Long> {

    // Custom method to find a URL by its short code
    Optional<UrlMapping> findByShortCode(String shortCode);
    
    // Spring Data JPA will also give us:
    // save()
    // findById()
    // findAll()
    // delete()
    // ...and more
}