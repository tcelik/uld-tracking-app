# uld-tracking-app

This repository contains a Spring Boot web proof-of-concept for ULD tracking with Railway Postgres support.

## Features

- Spring Web REST API
- Spring Data JPA persistence
- PostgreSQL driver for Railway Postgres
- H2 in-memory fallback for local development
- Sample ULD seed data loaded on startup

## Endpoints

- `GET /api/ulds` - List all ULDs
- `GET /api/ulds/{id}` - Get a ULD by ID
- `POST /api/ulds` - Create a ULD

## Railway Postgres Setup

1. Create a Railway project and add the PostgreSQL plugin.
2. Copy the generated connection variables into your Railway environment.
3. Ensure the following variables are available:
   - `JDBC_DATABASE_URL`
   - `JDBC_DATABASE_USERNAME`
   - `JDBC_DATABASE_PASSWORD`

Railway automatically provides a JDBC URL for the Postgres plugin. The app also supports H2 when these variables are not present.

## Run locally

Build and run:

```bash
mvn clean package
java -jar target/uld-tracking-app-0.0.1-SNAPSHOT.jar
```

Start with the Spring Boot plugin:

```bash
mvn spring-boot:run
```

## Notes

- Java 21 is configured in `pom.xml`
- The app listens on port `8080`
- When deployed to Railway, the service will bind to the port Railway assigns automatically.

This repository contains a simple Spring Boot web POC for ULD tracking.

## Features

- REST API with Spring Web
- Sample endpoints for listing and retrieving ULDs
- In-memory demo data store
- Basic integration test with `MockMvc`

## Endpoints

- `GET /api/ulds` - list all ULDs
- `GET /api/ulds/{id}` - get a single ULD by ID
- `POST /api/ulds` - create a new ULD

## Run locally

```bash
./mvnw spring-boot:run
```

Or build and run the jar:

```bash
./mvnw clean package
java -jar target/uld-tracking-app-0.0.1-SNAPSHOT.jar
```

## Notes

- Java 21 is configured in `pom.xml`
- The app listens on port `8080`
