package com.design.urlshortener.dto;



public class CreateShortUrlResponse {

    private String shortUrl;

    public CreateShortUrlResponse(String shortUrl) {
        this.shortUrl = shortUrl;
    }

    public String getShortUrl() {
        return shortUrl;
    }

	public void setShortUrl(String shortUrl) {
		this.shortUrl = shortUrl;
	}
    
    
}
