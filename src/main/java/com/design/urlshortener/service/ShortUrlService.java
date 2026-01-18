package com.design.urlshortener.service;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.design.urlshortener.cache.UrlCacheService;
import com.design.urlshortener.entity.ShortUrl;
import com.design.urlshortener.entity.UrlHashMapping;
import com.design.urlshortener.exception.ShortUrlNotFoundException;
import com.design.urlshortener.repository.UrlHashMappingRepository;
import com.design.urlshortener.repository.shorturlrepository;
import com.design.urlshortener.util.Base62Encoder;
import com.design.urlshortener.util.HashUtil;

import jakarta.transaction.Transactional;

@Service
public class ShortUrlService {

	private final shorturlrepository urlrepository;
	
	private final UrlCacheService cacheService;
	
	private final UrlHashMappingRepository hashRepository;
	
	private static final Logger log =
	        LoggerFactory.getLogger(ShortUrlService.class);


	
	public ShortUrlService(shorturlrepository urlrepository,UrlCacheService cacheService,UrlHashMappingRepository hashRepository)
	{
		this.hashRepository=hashRepository;
		this.urlrepository=urlrepository;
		this.cacheService = cacheService;
	}
	
	
	@Transactional
	public ShortUrl createShortUrl(String OriginalUrl, LocalDateTime expiresAt)
	{
		
		String urlHash = HashUtil.sha256(OriginalUrl);
		
		
		return hashRepository.findById(urlHash)
	            .map(mapping -> mapping.getShortUrl())
	            .orElseGet(() -> {
		
		
		ShortUrl shorturl=new ShortUrl();
		shorturl.setOriginalURL(OriginalUrl);	

		if(expiresAt!=null)
		shorturl.setExpiresAt(expiresAt);
		
		else
		{
			shorturl.setExpiresAt(LocalDateTime.now().plusDays(60));
			
		}
		
		ShortUrl saved=urlrepository.save(shorturl);
		saved.setShortCode(Base62Encoder.encode(saved.getId()));
		
		ShortUrl updated= urlrepository.save(saved);
		
		UrlHashMapping mapping = new UrlHashMapping();
        mapping.setUrlHash(urlHash);
        mapping.setShortUrl(updated);

        hashRepository.save(mapping);

        return updated;
		
	            });
		
		
		
	}
	public String getOriginalUrl(String shorturl)
	{
		
		 try {
		        String cachedUrl = cacheService.get(shorturl);
		        if (cachedUrl != null) {
		            return cachedUrl;
		        }
		    } catch (Exception e) {
		        // Redis is down or unreachable — log and continue
		        log.warn("Redis unavailable, falling back to DB for shortUrl={}", shorturl);
		    }
	    
	    
		ShortUrl shortUrl = urlrepository.findByShortCode(shorturl)
                .orElseThrow(() ->
                        new ShortUrlNotFoundException("Short URL not found"));
		
        if (!Boolean.TRUE.equals(shortUrl.getIsActive())) {
            throw new ShortUrlNotFoundException("Short URL is inactive");
        }
        
        if (shortUrl.getExpiresAt() != null &&
                shortUrl.getExpiresAt().isBefore(LocalDateTime.now())) {

                throw new ShortUrlNotFoundException("Short URL expired");
            }
        
        
        try {
            cacheService.put(shorturl, shortUrl.getOriginalURL());
        } catch (Exception e) {
            log.warn("Redis unavailable, skipping cache put for shortUrl={}", shorturl);
        }
        
        return shortUrl.getOriginalURL();
	}
}
