# High-Traffic URL Shortener

A production-grade URL shortening service designed for high read traffic, low latency, and scalability.  
Built with Spring Boot, MySQL, and Redis using real-world backend design principles.

---

## 🚀 Features

- URL shortening with Base62 encoding
- Fast redirects using Redis cache (cache-aside pattern)
- URL expiration with automatic cleanup
- Rate limiting using Redis (fixed window)
- Duplicate URL handling (idempotent creation)
- Asynchronous click analytics
- Graceful fallback when Redis is unavailable

---

## 🧠 Architecture Overview

- **Spring Boot** for REST APIs
- **MySQL** as the source of truth
- **Redis** for caching & rate limiting
- **Async processing** for analytics
- **Stateless services** for horizontal scaling

---

## 🛠 Tech Stack

- Java 21
- Spring Boot 3.x
- MySQL 8
- Redis
- Maven

---

## 📌 API Endpoints

### Create Short URL
```http
POST /api/v1/urls
