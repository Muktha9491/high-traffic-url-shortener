package com.design.urlshortener.dto;


import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;

import jakarta.validation.constraints.Pattern;

public class CreateShortUrlRequest {

    @NotBlank(message = "URL cannot be blank")
    @Pattern(
        regexp = "^(http|https)://.*$",
        message = "URL must start with http or https"
    )
    private String originalUrl;
    
    private LocalDateTime expiresAt;
    
    

	public LocalDateTime getExpiresAt() {
		return expiresAt;
	}

	public void setExpiresAt(LocalDateTime expiresAt) {
		this.expiresAt = expiresAt;
	}

	public String getOriginalUrl() {
		return originalUrl;
	}

	public void setOriginalUrl(String originalUrl) {
		this.originalUrl = originalUrl;
	}

    // Getter & Setter
}
