package tech.pinha.urlShortener.services;

import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tech.pinha.urlShortener.dto.UrlShortenerRequest;
import tech.pinha.urlShortener.entities.UrlEntity;
import tech.pinha.urlShortener.repositories.UrlRepository;

import java.time.LocalDateTime;

@Service
public class UrlService {

    @Autowired
    UrlRepository urlRepository;

    public String shortenUrl(UrlShortenerRequest request, HttpServletRequest servletRequest) {
        String shortUrl;

        do {
            shortUrl = RandomStringUtils.randomAlphanumeric(5, 10);
        } while(urlRepository.existsByShortUrl(shortUrl));

        urlRepository.save(new UrlEntity(request.url(), shortUrl, LocalDateTime.now().plusMinutes(1)));

        return servletRequest.getRequestURL().toString().replace("shorten-url", shortUrl);
    }
}
