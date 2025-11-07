package com.example.demo;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid; // For validation
import org.hibernate.validator.constraints.URL; // For URL validation
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Map;

@RestController
public class UrlController {

    private final UrlShortenerService urlShortenerService;

    public UrlController(UrlShortenerService urlShortenerService) {
        this.urlShortenerService = urlShortenerService;
    }

    @PostMapping("/shorten")
    public ResponseEntity<Map<String, String>> shortenUrl(@RequestBody @Valid ShortenRequest request, HttpServletRequest httpRequest) {
        
        String longUrl = request.url();
        String shortCode = urlShortenerService.shortenUrl(longUrl);
        
        // Build the full short URL (e.g., http://localhost:8080/aB1cD2)
        String shortUrl = httpRequest.getRequestURL().toString().replace("/shorten", "") + "/" + shortCode;

        return ResponseEntity.ok(Map.of("shortUrl", shortUrl));
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirectToLongUrl(@PathVariable String shortCode) {
        
        return urlShortenerService.getLongUrl(shortCode)
                .map(longUrl -> {
                    // Create HTTP headers for redirection
                    HttpHeaders headers = new HttpHeaders();
                    headers.setLocation(URI.create(longUrl));
                    
                    // Return an HTTP 302 Found (Redirect) response
                    return new ResponseEntity<Void>(headers, HttpStatus.FOUND);
                })
                .orElse(ResponseEntity.notFound().build()); // If short code not found, return 404
    }
}

record ShortenRequest(@URL String url) {}