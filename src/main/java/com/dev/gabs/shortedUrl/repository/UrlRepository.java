package com.dev.gabs.shortedUrl.repository;

import com.dev.gabs.shortedUrl.entities.UrlEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UrlRepository extends MongoRepository<UrlEntity, String> {

}
