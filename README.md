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

Client
↓
Spring Boot API
↓
Redis (cache, rate limit)
↓
MySQL (persistent storage)


- **Redis** is used for fast lookups
- **MySQL** guarantees durability and consistency
- Cache failures gracefully fall back to DB

---

## 🗄️ Database Schema (MySQL)

| Column        | Description                    |
|--------------|--------------------------------|
| id           | Auto-increment primary key     |
| original_url | Original long URL              |
| short_code   | Base62 encoded short URL       |
| expires_at   | Optional expiration timestamp  |
| is_active    | Soft delete / status flag      |
| created_at  | Audit timestamp                |

---

## 🔁 Redirect Flow (Cache-Aside)

1. Try Redis cache
2. If cache hit → redirect
3. If cache miss or Redis down → query DB
4. Populate Redis (best-effort)
5. Redirect user

This ensures:
- Low latency
- High availability
- No single point of failure

---

## 🧹 Expired URL Cleanup

- Scheduled background job
- Deletes expired URLs periodically
- Runs inside a transactional context

---

## 🐳 Docker Setup

### Start the system
```bash
docker compose up --build
Services:

Spring Boot App (8080)

MySQL (3306)

Redis (6379)

Database data is persisted using Docker volumes.

⚠️ Failure Handling

Redis downtime does not break redirects

DB remains the source of truth

System degrades gracefully

📈 Scalability Notes

Designed for read-heavy workloads

Can scale horizontally behind a load balancer

Redis can be clustered

DB can use read replicas

🧪 API Examples
Create Short URL
POST /api/v1/urls

Redirect
GET /{shortCode}

🧑‍💻 Tech Stack

Java 17

Spring Boot

Spring Data JPA

Redis

MySQL

Docker / Docker Compose
