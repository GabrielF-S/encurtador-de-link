package com.dev.gabs.shortedUrl.controller.impl;


import com.dev.gabs.shortedUrl.controller.UrlController;
import com.dev.gabs.shortedUrl.dto.ShortenUrlRequest;
import com.dev.gabs.shortedUrl.dto.ShortenUrlResponse;
import com.dev.gabs.shortedUrl.service.UrlService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping(value = "/api")
@RestController
public class UrlControllerImpl  implements UrlController {
    private  final UrlService service;

    public UrlControllerImpl(UrlService service) {
        this.service = service;
    }

    @Override
    public ResponseEntity<ShortenUrlResponse> shortenUrl(ShortenUrlRequest urlRequest, HttpServletRequest request) {
        String shortedUrl = request.getRequestURL()
                .toString()
                .replace("shorten-url", service.shortenUrl(urlRequest));

        return ResponseEntity.ok(new ShortenUrlResponse(shortedUrl));
    }

    @Override
    public ResponseEntity<Void> redirectTo(String id) {

        HttpHeaders headers = service.returnFullUrl(id);

        return ResponseEntity.status(HttpStatus.FOUND).headers(headers).build();
    }
}
