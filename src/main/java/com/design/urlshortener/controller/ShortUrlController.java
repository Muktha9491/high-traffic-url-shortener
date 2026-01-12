package com.design.urlshortener.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.design.urlshortener.dto.CreateShortUrlRequest;
import com.design.urlshortener.dto.CreateShortUrlResponse;
import com.design.urlshortener.entity.ShortUrl;
import com.design.urlshortener.service.ShortUrlService;

import java.io.IOException;

import org.springframework.http.HttpStatus;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/urls")
public class ShortUrlController {
	
	private final ShortUrlService shorturlservice;
	
	public ShortUrlController(ShortUrlService shorturlservice)
	{
		this.shorturlservice=shorturlservice;
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public CreateShortUrlResponse createShortUrl(
            @Valid @RequestBody CreateShortUrlRequest request) {

        ShortUrl saved = shorturlservice.createShortUrl(request.getOriginalUrl(),request.getExpiresAt());

        // TEMP short URL (improved in next phases)
        String shortUrl = "http://localhost:8080/api/v1/urls/" + saved.getShortCode();

        return new CreateShortUrlResponse(shortUrl);
    }
	
	@GetMapping("/{shortcode}")
	public void  getoriginalurl(@PathVariable String shortcode, HttpServletResponse response) throws IOException
	{
		String originalurl=  shorturlservice.getOriginalUrl(shortcode);
		response.sendRedirect(originalurl);
	}
	

}
