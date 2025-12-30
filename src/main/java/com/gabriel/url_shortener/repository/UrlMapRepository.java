package com.gabriel.url_shortener.repository;

import com.gabriel.url_shortener.entity.UrlMap;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UrlMapRepository extends JpaRepository<UrlMap, Long> {

    Optional<UrlMap> findByShortCode(String shortCode);
}
