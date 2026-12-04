# Springdoc

Springdoc generates an OpenAPI specification from our Spring MVC controller and provides Swagger UI for trying the user CRUD API in a browser.

## 1. Add the Maven dependency

Add this dependency inside the `<dependencies>` section of `pom.xml`. The demo already includes it in [pom.xml](../pom.xml).

```xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>3.2.1</version>
</dependency>
```

Spring Boot configures Springdoc and Swagger UI automatically when the starter is on the classpath. [Springdoc setup documentation](https://springdoc.org/#getting-started)

## 2. Run the app

With Docker running, start the application from the `mysql-demo` directory. See the [Docker Compose guide](01-docker-compose.md) if you need to change the MySQL port.

```sh
./mvnw spring-boot:run
```

## 3. Try the user API

Open [Swagger UI](http://localhost:8080/swagger-ui/index.html), expand `GET /api/v1/users/`, and select **Try it out**, then **Execute**. Expect `200 OK` with a JSON array. On a fresh database, the array is empty.
