package tech.pinha.urlShortener.controllers;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.pinha.urlShortener.dto.UrlShortenerRequest;
import tech.pinha.urlShortener.dto.UrlShortenerResponse;
import tech.pinha.urlShortener.repositories.UrlRepository;
import tech.pinha.urlShortener.services.UrlService;

import java.net.URI;

@RestController
public class UrlController {

    @Autowired
    UrlService urlService;

    @Autowired
    UrlRepository urlRepository;

    @PostMapping(value = "/shorten-url")
    public ResponseEntity<UrlShortenerResponse> shortenUrl(@RequestBody UrlShortenerRequest request,
                                                           HttpServletRequest servletRequest) {

        var redirectUrl = urlService.shortenUrl(request, servletRequest);

        return ResponseEntity.ok(new UrlShortenerResponse(redirectUrl));
    }

    @GetMapping("/{shortUrl}")
    public ResponseEntity<Void> redirect(@PathVariable String shortUrl) {
        var url = urlRepository.findByShortUrl(shortUrl);

        if(url == null) {
            return ResponseEntity.notFound().build();
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create(url.getOriginalUrl()));

        return ResponseEntity.status(HttpStatus.FOUND).headers(headers).build();
    }
}
