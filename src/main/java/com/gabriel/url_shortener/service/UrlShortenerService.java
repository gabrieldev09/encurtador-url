package com.gabriel.url_shortener.service;


import com.gabriel.url_shortener.entity.UrlMap;
import com.gabriel.url_shortener.repository.UrlMapRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
public class UrlShortenerService {

    private final UrlMapRepository urlMapRepository;

    public UrlShortenerService(UrlMapRepository urlMapRepository) {
        this.urlMapRepository = urlMapRepository;
    }

    private String gerarCodigo(){
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder codigo = new StringBuilder();
        Random random = new Random();

        for(int i = 0; i < 6; i++){
            int index = random.nextInt(caracteres.length());
            codigo.append(caracteres.charAt(index));
        }
        return codigo.toString();
    }

    public UrlMap encurtador(String originalUrl){
        UrlMap urlMap = new UrlMap();
        urlMap.setOriginalUrl(originalUrl);
        urlMap.setShortCode(gerarCodigo());
        urlMap.setCreatedAt(LocalDateTime.now());

        return urlMapRepository.save(urlMap);
    }

    public Optional<UrlMap> buscarPorCodigo(String shortCode){
        return urlMapRepository.findByShortCode(shortCode);
    }

}

