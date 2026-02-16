package com.dev.gabs.shortedUrl.service;

import com.dev.gabs.shortedUrl.dto.ShortenUrlRequest;
import org.springframework.http.HttpHeaders;


public interface UrlService {
    String shortenUrl(ShortenUrlRequest urlRequest);

    HttpHeaders returnFullUrl(String id);
}
