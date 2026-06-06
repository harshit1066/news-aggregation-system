# News Aggregation System

A Spring Boot application that ingests news from multiple sources, normalizes the data into a unified format, and exposes APIs for retrieving and filtering news articles.

## Features

- Ingest news from multiple sources:
    - CNN
    - BBC
    - Reuters
- Normalize source-specific data into a common model
- Store news articles in H2 database
- List all news articles
- Filter by source
- Filter by category
- Sort news by recency

---

## Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- H2 Database
- Maven
- Jackson

---

## Project Structure

```text
src/main/java

├── controller
├── model
├── repository
├── service
├── source
└── runner
```

## Unified News Model

Each article contains:

- Article ID
- Title
- Summary
- Source Name
- Publication Timestamp
- Article URL
- Category

---

## API Endpoints

### Get All News

```http
GET /news
```

### Filter By Source

```http
GET /news?source=CNN
```

### Filter By Category

```http
GET /news?category=Sports
```

### Sort By Recency

```http
GET /news?sort=recent
```

### Filter By Source And Category

```http
GET /news?source=BBC&category=Technology
```

---

## How To Run

Clone the repository:

```bash
git clone https://github.com/harshit1066/news-aggregation-system.git
```

Navigate to project:

```bash
cd news-aggregation-system
```

Run application:

```bash
mvn spring-boot:run
```

Application starts on:

```text
http://localhost:8080
```

---

## Sample Response

```json
[
  {
    "articleId": "1",
    "title": "India wins match",
    "summary": "India beats Australia by 5 wickets",
    "sourceName": "CNN",
    "publishedAt": "2026-06-06T10:00:00",
    "articleUrl": "https://cnn.com/news/1",
    "category": "Sports"
  }
]
```

---
---

## Design Highlights

- Strategy Pattern using `NewsSourceClient`
- Extensible architecture for adding new news sources
- Separation of concerns using Controller, Service, Repository layers