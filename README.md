# Stuce

Stuce is a web application for study groups. Students can create study rooms
and join them using invitation codes. The web interface and REST API share
the same application logic and PostgreSQL database.

## Run locally with Docker Compose

Install Git and start Docker Desktop. In PowerShell, run:

```powershell
git clone https://github.com/figge94/stuce.git
cd stuce
Copy-Item .env.example .env
```

Set `DB_NAME`, `DB_USERNAME`, and `DB_PASSWORD` in `.env`.
Keep `.env` local and out of version control.

```powershell
docker compose up --build -d
```

- [Room list](http://localhost:8081/rooms)
- [Rooms REST API](http://localhost:8081/api/rooms)

## Verify the application

1. Open `http://localhost:8081/rooms` and create a room named `Docker-test`.
2. Open `http://localhost:8081/api/rooms` and check that the room appears in
   the JSON response. This confirms that the web interface and REST API
   share the same data.
3. Recreate the containers:

   ```powershell
   docker compose down
   docker compose up -d
   ```

4. Reload the API response. The room should still be there because PostgreSQL
   stores its data in the `postgres_data` volume.

## Architecture

`RoomController` handles browser requests and renders HTML with Thymeleaf.
`RoomApiController` handles HTTP requests under `/api/rooms` and returns JSON.
Both controllers receive the same `RoomService` through constructor dependency
injection. The service manages room operations and uses Spring Data JPA
repositories to read and write data.

PostgreSQL fits Stuce because users and rooms have a many-to-many relationship.
A membership links a user to a room and records their role in that room.

## Rooms REST API

Base URL: `http://localhost:8081`

| Method | Endpoint | Purpose | Success status |
| --- | --- | --- | --- |
| GET | `/api/rooms` | List rooms | `200 OK` |
| GET | `/api/rooms/{id}` | Get a room by ID | `200 OK` |
| POST | `/api/rooms` | Create a room | `201 Created` |
| PUT | `/api/rooms/{id}` | Update a room | `200 OK` |
| DELETE | `/api/rooms/{id}` | Delete a room | `204 No Content` |

An endpoint is a URL that accepts an HTTP request. The JSON payload for
creating a room contains `displayName`, `name`, and `description`.
For updates, send `name` and `description`. The API returns `400 Bad Request`
for invalid input and `404 Not Found` when a room does not exist.