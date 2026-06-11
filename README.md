# URL Shortener

A backend URL Shortener service built using Java, Spring Boot, Spring Data JPA, and MySQL.

## Features

* Generate short URLs from long URLs
* Redirect users using short codes
* Track click counts
* Track last accessed timestamp
* Store URL mappings in MySQL

## Tech Stack

* Java 17
* Spring Boot
* Spring Data JPA (Hibernate)
* MySQL
* Maven
* Git

## Architecture

Controller
↓
Service
↓
Repository
↓
MySQL Database

## API Endpoints

### Create Short URL

POST `/api/urls`

Request:

```json
{
  "originalUrl": "https://google.com"
}
```

Response:

```json
{
  "id": 1,
  "shortCode": "b"
}
```

### Redirect

GET `/api/urls/{shortCode}`

Example:

```
GET /api/urls/b
```

Redirects to the original URL using HTTP 302.

## Database Schema

### UrlMapping

| Column         | Description                     |
| -------------- | ------------------------------- |
| id             | Primary Key                     |
| originalUrl    | Original long URL               |
| shortCode      | Generated short code            |
| clickCount     | Number of redirects             |
| createdAt      | Creation timestamp              |
| lastAccessedAt | Last access timestamp           |
| expiryDate     | Reserved for future enhancement |

## Future Enhancements

* URL validation
* Custom aliases
* URL expiration
* Swagger/OpenAPI documentation
* Docker support
* Caching with Redis
* Analytics dashboard
