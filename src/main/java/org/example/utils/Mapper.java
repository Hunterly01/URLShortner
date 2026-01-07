package org.example.utils;

import org.example.data.models.Url;
import org.example.dtos.request.UrlRequest;
import org.example.dtos.response.UrlResponse;

public class Mapper {
    public static UrlResponse  UrlResponseMapper(Url urlMap) {
        UrlResponse response = new UrlResponse();
        response.setOriginalUrl(urlMap.getOriginalUrl());
        response.setShortUrl("http://localhost:8080/url/" + urlMap.getShortUrl());
        return response;
    }
}

