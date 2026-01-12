package com.design.urlshortener.repository;


import com.design.urlshortener.entity.UrlHashMapping;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UrlHashMappingRepository extends JpaRepository<UrlHashMapping, String> {
}
