package com.gabriel.url_shortener.Controller;

import com.gabriel.url_shortener.dto.UrlRequest;
import com.gabriel.url_shortener.entity.UrlMap;
import com.gabriel.url_shortener.service.UrlShortenerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class UrlShortenerController {

    private final UrlShortenerService urlShortenerService;

    public UrlShortenerController(UrlShortenerService urlShortenerService){
        this.urlShortenerService = urlShortenerService;
    }

    @PostMapping("/shorten")
    public UrlMap encurtar(@RequestBody UrlRequest request) {
        return urlShortenerService.encurtador(request.getUrl());
    }
    
    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirecionar(@PathVariable String shortCode){
        Optional<UrlMap> urlMap = urlShortenerService.buscarPorCodigo(shortCode);
        
        if(urlMap.isPresent()){
            return ResponseEntity
                    .status(HttpStatus.FOUND)
                    .header("Location", urlMap.get().getOriginalUrl())
                    .build();
        }
        
        return ResponseEntity.notFound().build();
    }

}
