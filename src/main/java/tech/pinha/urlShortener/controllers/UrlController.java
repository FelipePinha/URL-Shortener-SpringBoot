package tech.pinha.urlShortener.controllers;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import tech.pinha.urlShortener.dto.UrlShortenerRequest;
import tech.pinha.urlShortener.dto.UrlShortenerResponse;
import tech.pinha.urlShortener.services.UrlService;

@RestController
public class UrlController {

    @Autowired
    UrlService urlService;

    @PostMapping(value = "/shorten-url")
    public ResponseEntity<UrlShortenerResponse> shortenUrl(@RequestBody UrlShortenerRequest request,
                                                           HttpServletRequest servletRequest) {

        var redirectUrl = urlService.shortenUrl(request, servletRequest);

        return ResponseEntity.ok(new UrlShortenerResponse(redirectUrl));
    }
}
