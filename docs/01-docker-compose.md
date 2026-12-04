# Run MySQL with Docker Compose

Run the commands in this guide from the `mysql-demo` directory with Docker running. Check that the Compose plugin is available with `docker compose version`.

## Let Spring Boot manage MySQL

```sh
./mvnw spring-boot:run
```

Spring Boot finds [compose.yaml](../compose.yaml), starts the MySQL service if needed, and configures the database connection. Press Ctrl+C to stop the application. Spring Boot also stops services it started. If MySQL was already running through Compose, it continues running.

| Setting | Default |
| --- | --- |
| MySQL image | `mysql:8.4.13.1` |
| MySQL host port | `3308` |
| MySQL container port | `3306` |
| Database | `mydatabase` |
| Application user | `myuser` |
| Application user password | `secret` |
| HTTP port | `8080` |

To use a different MySQL host port, set `MYSQL_PORT` before starting the application or Compose. Use the same value in every terminal that starts either one.

```sh
export MYSQL_PORT=3309
./mvnw spring-boot:run
```

## Manage MySQL yourself for the executable JAR

Build the JAR and start MySQL.

```sh
./mvnw package
docker compose up -d
docker compose ps
docker compose logs --tail=50 mysql
```

Wait until the MySQL log reports that it is ready for connections on port `3306`, then start the application.

```sh
java -jar target/mysql-demo-0.0.1-SNAPSHOT.jar
```

The packaged JAR uses the JDBC connection in [application.properties](../src/main/resources/application.properties). It defaults to `jdbc:mysql://localhost:3308/mydatabase`. If you set `MYSQL_PORT` when starting Compose, set the same value when launching the JAR.

Use `docker compose stop` to stop the manually started database and keep its data for the next run.

```sh
docker compose stop
```

To reset the demo database, stop the app and run `docker compose down --volumes`. This removes the Compose container and its database volume, including saved users.
