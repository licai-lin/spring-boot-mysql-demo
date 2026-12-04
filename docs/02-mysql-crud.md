# User CRUD API

Start the app using the [Docker Compose guide](01-docker-compose.md). Keep the trailing slash on the collection URL for create and list requests.

| Method | Path | Success response |
| --- | --- | --- |
| `POST` | `/api/v1/users/` | `201 Created` with the user and its `Location` header |
| `GET` | `/api/v1/users/` | `200 OK` with an array of users |
| `GET` | `/api/v1/users/{id}` | `200 OK` with the requested user |
| `PUT` | `/api/v1/users/{id}` | `200 OK` with the updated user |
| `DELETE` | `/api/v1/users/{id}` | `204 No Content` |

For `POST` and `PUT`, send JSON with nonblank `name` and `email`. Use a unique email and keep each value within 100 characters. Requests for an unknown user ID return `404 Not Found`.

## Try it with curl

```sh
BASE_URL=http://localhost:8080/api/v1/users

curl -i -X POST "$BASE_URL/" \
  -H 'Content-Type: application/json' \
  -d '{"name":"Ada Lovelace","email":"ada@example.test"}'
```

Replace `1` with the `id` returned by the create request, then run these commands in the same terminal.

```sh
USER_ID=1

curl -i "$BASE_URL/"
curl -i "$BASE_URL/$USER_ID"

curl -i -X PUT "$BASE_URL/$USER_ID" \
  -H 'Content-Type: application/json' \
  -d '{"name":"Ada Byron","email":"ada@example.test"}'

curl -i -X DELETE "$BASE_URL/$USER_ID"
```
