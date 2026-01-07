package org.example.services;

import org.example.data.models.Url;
import org.example.dtos.request.UrlRequest;
import org.example.dtos.response.UrlResponse;

public interface UrlService {
    UrlResponse createUrl(UrlRequest request);
    Url getOriginalUrlAndIncrementClicks(String shortUrl);
}
