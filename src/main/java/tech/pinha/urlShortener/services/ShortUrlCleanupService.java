package tech.pinha.urlShortener.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tech.pinha.urlShortener.repositories.UrlRepository;

import java.time.LocalDateTime;

@Service
public class ShortUrlCleanupService {

    @Autowired
    private UrlRepository urlRepository;

    @Scheduled(fixedRate = 60000)
    public void cleanExpired() {
        urlRepository.deleteAllByExpiresAtBefore(LocalDateTime.now());
    }
}
