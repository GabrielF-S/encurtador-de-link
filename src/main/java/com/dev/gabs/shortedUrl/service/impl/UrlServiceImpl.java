package com.dev.gabs.shortedUrl.service.impl;

import com.dev.gabs.shortedUrl.dto.ShortenUrlRequest;
import com.dev.gabs.shortedUrl.entities.UrlEntity;
import com.dev.gabs.shortedUrl.exceptions.UrlNotFoundException;
import com.dev.gabs.shortedUrl.repository.UrlRepository;
import com.dev.gabs.shortedUrl.service.UrlService;
import org.apache.commons.lang3.RandomStringUtils;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.Optional;


@Service
public class UrlServiceImpl implements UrlService {

    private static final org.slf4j.Logger log = LoggerFactory.getLogger(UrlServiceImpl.class);
    private final UrlRepository repository;

    public UrlServiceImpl(UrlRepository repository) {
        this.repository = repository;
    }

    @Override
    public String shortenUrl(ShortenUrlRequest urlRequest) {

        String id;
        do {
             id = RandomStringUtils.randomAlphabetic(5, 10);
        }while (repository.existsById(id));


        UrlEntity saved = repository.save(new UrlEntity(id, urlRequest.url(), LocalDateTime.now().plusMinutes(1)));

        return saved.getId();

    }

    @Override
    public HttpHeaders returnFullUrl(String id) {
        Optional<UrlEntity> url = repository.findById(id);
        if (url.isEmpty()){
            throw new UrlNotFoundException("Url not found");

        }

        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create(url.get().getFullUrl()));
        return  headers;
    }
}
