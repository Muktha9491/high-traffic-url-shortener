package com.design.urlshortener.entity;


import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "url_hash_mapping")
public class UrlHashMapping {

    @Id
    @Column(length = 64)
    private String urlHash;

    @OneToOne
    @JoinColumn(name = "short_url_id", nullable = false)
    private ShortUrl shortUrl;

    private LocalDateTime createdAt = LocalDateTime.now();

	public String getUrlHash() {
		return urlHash;
	}

	public void setUrlHash(String urlHash) {
		this.urlHash = urlHash;
	}

	public ShortUrl getShortUrl() {
		return shortUrl;
	}

	public void setShortUrl(ShortUrl shortUrl) {
		this.shortUrl = shortUrl;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
    
    

    // getters & setters
}
