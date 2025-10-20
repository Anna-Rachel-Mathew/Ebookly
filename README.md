# E-Book Maker

Java Spring Boot backend with H2 and a static HTML/CSS/JS frontend.

## Run locally

Requirements: Java 17, Maven.

- Build and run:

```bash
mvn spring-boot:run
```

Then open `http://localhost:8080/index.html`.

- H2 console: `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:file:./data/ebook`).

## API
- POST `/api/auth/register` { username, password, displayName }
- POST `/api/auth/login` { username, password }
- POST `/api/auth/logout`
- GET `/api/auth/me`
- POST `/api/books` { title, description, pages: string[] } (auth required)
- GET `/api/books`
- GET `/api/books/{id}/pages`
- DELETE `/api/books/{id}` (author only)
