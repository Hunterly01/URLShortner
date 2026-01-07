package org.example.services;

import org.example.data.models.Url;
import org.example.data.repositories.UrlRepository;
import org.example.dtos.request.UrlRequest;
import org.example.dtos.response.UrlResponse;
import org.example.exceptions.InvalidUrlFormatException;
import org.example.exceptions.UrlCannotBeEmptyException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

import static org.example.utils.Mapper.UrlResponseMapper;


@Service
public class UrlServiceImpl implements UrlService {
    @Autowired
    private UrlRepository urlRepository;

    @Override
    public UrlResponse createUrl(UrlRequest request) {
        if (request == null || request.getOriginalUrl() == null) {
            throw new UrlCannotBeEmptyException("Url Cannot be Empty");
        }
        String myUrl = request.getOriginalUrl().trim();
        if(!isValidUrl(myUrl)) {
            throw new InvalidUrlFormatException("invalid url");
        }

        String shortCode = generateCode();
        Url url = new Url();
        url.setOriginalUrl(myUrl);
        url.setShortUrl(shortCode);
        urlRepository.save(url);

        return UrlResponseMapper(url);
    }

    private boolean isValidUrl(String url) {
        return url.startsWith("http://") || url.startsWith("https://");
    }

    private String generateCode() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 6);
    }

    @Override
    public Url getOriginalUrlAndIncrementClicks(String shortUrl) {
        Optional<Url> optional = urlRepository.findByShortUrl(shortUrl);
        if (optional.isEmpty()) {
            throw new InvalidUrlFormatException("Short Url Not Found");
        }
        Url url = optional.get();
        url.setClicks(url.getClicks() + 1);
        urlRepository.save(url);

        return url;
    }
}
