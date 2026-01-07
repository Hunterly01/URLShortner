package org.example.controller;
import org.example.dtos.request.UrlRequest;
import org.example.dtos.response.ApiResponse;
import org.example.exceptions.UrlShortnerExceptions;
import org.example.services.UrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/url")
public class UrlController {
    @Autowired
    private UrlService urlService;

    @PostMapping("/createUrl")
    public ResponseEntity<?> url(@RequestBody UrlRequest urlRequest) {
        try {
            return new ResponseEntity<>(new ApiResponse(true, urlService.createUrl(urlRequest)), HttpStatus.CREATED);
        } catch (UrlShortnerExceptions e) {
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/{shortUrl}")
    public ResponseEntity<?> redirect(@PathVariable("shortUrl") String shortUrl) {
        try {
            String originalUrl = urlService.getOriginalUrlAndIncrementClicks(shortUrl).getOriginalUrl();
            return ResponseEntity.status(302)
                    .header("Location", originalUrl)
                    .build();
        } catch (UrlShortnerExceptions e) {
            return ResponseEntity.notFound().build();
        }
    }
}
