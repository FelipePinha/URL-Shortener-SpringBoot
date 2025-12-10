package tech.pinha.urlShortener.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("/shortener-url")
public class UrlShortenerController {

    @PostMapping
    public ResponseEntity<Void> shortenUrl(@PathVariable String fullUrl) {


        return ResponseEntity.ok().build();
    }
}
