# Smart Campus Sensor API

A REST API for managing campus rooms, the sensors in them and each sensor's readings. Built with Java, JAX-RS (Jersey) and an embedded Grizzly server. Data lives in memory, with no database.

Coursework for 5COSC022W Client-Server Architectures (University of Westminster / Informatics Institute of Technology).

## Features

- Rooms: list, get, create, update, delete, and list the sensors in a room.
- Sensors: list (filter with `?type=`), get, create, update, delete. A sensor must belong to an existing room.
- Readings as a sub-resource of a sensor: list, get, create, delete.
- Rules enforced by the API: a room with sensors cannot be deleted (409), a sensor in `MAINTENANCE` rejects new readings (403), and required fields are validated (400). Missing resources return 404.
- Exception mappers return structured JSON errors, including a catch-all for unexpected errors.
- A request and response logging filter.
- A discovery endpoint at `/api/v1/` that lists the routes.
- Sample rooms and sensors are seeded at startup.

## Tech stack

Java 17, Maven, Jersey 2.41 (JAX-RS), Grizzly HTTP server, Jackson JSON, in-memory collections. The Maven Shade plugin builds a single runnable jar.

## Getting started

```bash
mvn clean package
java -jar target/smart-campus-api.jar
```

The server starts at `http://localhost:8080/api/v1/`. Try it:

```bash
curl http://localhost:8080/api/v1/
curl http://localhost:8080/api/v1/rooms
curl "http://localhost:8080/api/v1/sensors?type=TEMPERATURE"
```

No environment variables. There is no test suite. Data resets on every restart.

## Endpoints

| Path | Methods |
|---|---|
| `/api/v1/` | GET |
| `/api/v1/rooms` | GET, POST |
| `/api/v1/rooms/{id}` | GET, PUT, DELETE |
| `/api/v1/rooms/{id}/sensors` | GET |
| `/api/v1/sensors` | GET (optional `type`), POST |
| `/api/v1/sensors/{id}` | GET, PUT, DELETE |
| `/api/v1/sensors/{id}/readings` | GET, POST |
| `/api/v1/sensors/{id}/readings/{rid}` | GET, DELETE |

## Project structure

```text
src/main/java/com/smartcampus/
  Main.java        Starts Grizzly
  config/          JAX-RS application (base path /api/v1)
  model/           Room, Sensor, SensorReading
  resource/        Discovery, Room, Sensor, Reading resources
  storage/         DataStore (in-memory, seeded)
  exception/       Custom exceptions and error body
  mapper/          Exception mappers
  filter/          LoggingFilter
```
