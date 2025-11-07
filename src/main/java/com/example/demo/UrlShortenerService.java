package com.example.demo;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.Random;
@Service
public class UrlShortenerService {

    private final UrlMappingRepository urlMappingRepository;
    private static final String ALLOWED_CHARACTERS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int SHORT_CODE_LENGTH = 6;

    public UrlShortenerService(UrlMappingRepository urlMappingRepository) {
        this.urlMappingRepository = urlMappingRepository;
    }

    public String shortenUrl(String longUrl) {
        String shortCode;
        do {
            shortCode = generateShortCode();
        } while (urlMappingRepository.findByShortCode(shortCode).isPresent());

        UrlMapping newMapping = new UrlMapping(longUrl, shortCode);
        urlMappingRepository.save(newMapping);

        return shortCode;
    }

    public Optional<String> getLongUrl(String shortCode) {
        Optional<UrlMapping> mapping = urlMappingRepository.findByShortCode(shortCode);
        return mapping.map(UrlMapping::getLongUrl);
    }
    private String generateShortCode() {
        StringBuilder sb = new StringBuilder(SHORT_CODE_LENGTH);
        Random random = new Random();
        for (int i = 0; i < SHORT_CODE_LENGTH; i++) {
            sb.append(ALLOWED_CHARACTERS.charAt(random.nextInt(ALLOWED_CHARACTERS.length())));
        }
        return sb.toString();
    }
}