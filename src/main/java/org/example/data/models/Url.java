package org.example.data.models;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Url {
    private String id;
    private String originalUrl;
    private String shortUrl;
    private LocalDateTime createdOn = LocalDateTime.now();
    private int clicks;
}
