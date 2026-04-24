# Smart Campus API

A RESTful backend API for managing university campus rooms, sensors, and sensor readings.
Built using **Java, Maven, and JAX-RS/Jersey** with an embedded Grizzly server.

This project uses **in-memory Java collections** such as `HashMap` and `ArrayList`.
No database is used, in line with the coursework requirements.

---

## Module

**5COSC022W — Client-Server Architectures**
University of Westminster / Informatics Institute of Technology

---

## Tech Stack

- Java 17
- Maven
- JAX-RS / Jersey 2.41
- Grizzly Embedded HTTP Server
- Jackson JSON
- Java Collections for in-memory storage
- JAX-RS Filters for request/response logging

---

## Features Implemented

- RESTful API design
- Room management
- Sensor management
- Sensor readings as nested sub-resources
- Query parameter filtering for sensors
- In-memory data storage
- Custom exception handling
- Structured JSON error responses
- Request and response logging
- Embedded server startup using `Main.java`

---

## Project Structure

```text
src/main/java/com/smartcampus/
├── Main.java
├── config/
│   └── AppConfig.java
├── model/
│   ├── Room.java
│   ├── Sensor.java
│   └── SensorReading.java
├── resource/
│   ├── DiscoveryResource.java
│   ├── RoomResource.java
│   ├── SensorResource.java
│   └── ReadingResource.java
├── storage/
│   └── DataStore.java
├── exception/
│   ├── BadRequestException.java
│   ├── ConflictException.java
│   ├── ResourceNotFoundException.java
│   └── ErrorResponse.java
├── mapper/
│   ├── BadRequestExceptionMapper.java
│   ├── ConflictExceptionMapper.java
│   ├── ResourceNotFoundExceptionMapper.java
│   └── GenericExceptionMapper.java
└── filter/
    └── LoggingFilter.java
```
