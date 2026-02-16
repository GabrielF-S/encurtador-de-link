package com.dev.gabs.shortedUrl.controller;

import com.dev.gabs.shortedUrl.dto.ShortenUrlRequest;
import com.dev.gabs.shortedUrl.dto.ShortenUrlResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public interface UrlController {


    @PostMapping(value = "/shorten-url")
    ResponseEntity<ShortenUrlResponse> shortenUrl(@RequestBody ShortenUrlRequest urlRequest, HttpServletRequest request);

    @GetMapping("{id}")
    ResponseEntity<Void> redirectTo(@PathVariable String id);
}
