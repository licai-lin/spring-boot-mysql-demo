# Spring Boot MySQL Demo

This demo exposes a user CRUD API backed by MySQL and Spring Data JPA. Docker Compose runs MySQL locally, and the Spring Boot application runs on your machine.

## Quick start

You need JDK 25 and a running Docker engine with the Docker Compose plugin. The project includes the Maven Wrapper.

From the `mysql-demo` directory, start the application with the Maven Wrapper.

```sh
./mvnw spring-boot:run
```

Spring Boot starts the MySQL service from `compose.yaml`. If host port `3308` is already in use, set `MYSQL_PORT` as shown in the [Docker Compose guide](docs/01-docker-compose.md#let-spring-boot-manage-mysql).

Once the application is running, list the users.

```sh
curl http://localhost:8080/api/v1/users/
```

On a fresh database, the response is `[]`. You can also try the API through [Swagger UI](http://localhost:8080/swagger-ui/index.html).

## Guides

- [Docker Compose](docs/01-docker-compose.md) covers starting MySQL, changing its host port, and running the packaged JAR.
- [MySQL CRUD](docs/02-mysql-crud.md) lists the user API endpoints and shows how to call them with `curl`.
- [Springdoc](docs/03-springdoc-openapi.md) shows how to integrate the Maven starter and verify it with the user API.

Run the integration test with `./mvnw test`. It requires Docker and starts its own MySQL container through Testcontainers.
