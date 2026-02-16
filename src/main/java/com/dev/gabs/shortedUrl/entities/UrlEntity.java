package com.dev.gabs.shortedUrl.entities;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "urls")
public class UrlEntity {
    @Id
    private String id;

    private String fullUrl;

    @Indexed(expireAfter = "0")
    private LocalDateTime expiredAt;


    public UrlEntity() {
    }

    public UrlEntity(String id, String fullUrl, LocalDateTime expiredAt) {
        this.id = id;
        this.fullUrl = fullUrl;
        this.expiredAt = expiredAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFullUrl() {
        return fullUrl;
    }

    public void setFullUrl(String fullUrl) {
        this.fullUrl = fullUrl;
    }

    public LocalDateTime getExpiredAt() {
        return expiredAt;
    }

    public void setExpiredAt(LocalDateTime expiredAt) {
        this.expiredAt = expiredAt;
    }
}
