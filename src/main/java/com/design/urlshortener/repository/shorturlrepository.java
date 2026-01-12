package com.design.urlshortener.repository;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.design.urlshortener.entity.ShortUrl;

public interface shorturlrepository extends JpaRepository<ShortUrl,Long> {
	
	Optional<ShortUrl> findByShortCode(String shortCode);

	@Modifying
	@Query("DELETE FROM ShortUrl s WHERE s.expiresAt < :now")
	void deleteExpired(@Param("now") LocalDateTime now);


}
