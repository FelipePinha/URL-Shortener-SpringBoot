package tech.pinha.urlShortener.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tech.pinha.urlShortener.entities.UrlEntity;

import java.time.LocalDateTime;
import java.util.Optional;

public interface UrlRepository extends JpaRepository<UrlEntity, String> {

    Optional<UrlEntity> findByShortUrlAndExpiresAtAfter(String shortCode, LocalDateTime now);

    void deleteAllByExpiresAtBefore(LocalDateTime dateTime);

    boolean existsByShortUrl(String shortUrl);

    UrlEntity findByShortUrl(String shortUrl);
}
