package com.smartcampus.storage;

import com.smartcampus.model.Room;
import com.smartcampus.model.Sensor;
import com.smartcampus.model.SensorReading;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * Singleton in-memory data store.
 * All data lives in HashMaps keyed by integer ID.
 * AtomicInteger counters guarantee unique, incrementing IDs.
 */
public class DataStore {

    private static DataStore instance;

    private final Map<Integer, Room>          rooms    = new HashMap<>();
    private final Map<Integer, Sensor>        sensors  = new HashMap<>();
    private final Map<Integer, SensorReading> readings = new HashMap<>();

    private final AtomicInteger roomIdCounter    = new AtomicInteger(1);
    private final AtomicInteger sensorIdCounter  = new AtomicInteger(1);
    private final AtomicInteger readingIdCounter = new AtomicInteger(1);

    private DataStore() {
        seedData();
    }

    public static synchronized DataStore getInstance() {
        if (instance == null) {
            instance = new DataStore();
        }
        return instance;
    }

    // ---------------------------------------------------------------
    // Seed data — available immediately on startup
    // ---------------------------------------------------------------
    private void seedData() {
        Room r1 = new Room(roomIdCounter.getAndIncrement(), "CS Lab A",          "Block A, Floor 1", 30,  "LAB");
        Room r2 = new Room(roomIdCounter.getAndIncrement(), "Lecture Hall 101",   "Block B, Floor 1", 120, "LECTURE_HALL");
        Room r3 = new Room(roomIdCounter.getAndIncrement(), "Staff Office 201",   "Block C, Floor 2", 10,  "OFFICE");
        rooms.put(r1.getId(), r1);
        rooms.put(r2.getId(), r2);
        rooms.put(r3.getId(), r3);

        Sensor s1 = new Sensor(sensorIdCounter.getAndIncrement(), 1, "TEMPERATURE", "ACTIVE",   "Ceiling - North");
        Sensor s2 = new Sensor(sensorIdCounter.getAndIncrement(), 1, "HUMIDITY",    "ACTIVE",   "Wall - East");
        Sensor s3 = new Sensor(sensorIdCounter.getAndIncrement(), 2, "CO2",         "ACTIVE",   "Ceiling - Centre");
        Sensor s4 = new Sensor(sensorIdCounter.getAndIncrement(), 2, "MOTION",      "INACTIVE", "Door Frame");
        sensors.put(s1.getId(), s1);
        sensors.put(s2.getId(), s2);
        sensors.put(s3.getId(), s3);
        sensors.put(s4.getId(), s4);

        SensorReading rd1 = new SensorReading(readingIdCounter.getAndIncrement(), 1, 22.5, "°C");
        SensorReading rd2 = new SensorReading(readingIdCounter.getAndIncrement(), 1, 23.1, "°C");
        SensorReading rd3 = new SensorReading(readingIdCounter.getAndIncrement(), 2, 65.0, "%");
        readings.put(rd1.getId(), rd1);
        readings.put(rd2.getId(), rd2);
        readings.put(rd3.getId(), rd3);
    }

    // ---------------------------------------------------------------
    // ROOM CRUD
    // ---------------------------------------------------------------
    public List<Room> getAllRooms() {
        return new ArrayList<>(rooms.values());
    }

    public Room getRoomById(int id) {
        return rooms.get(id);
    }

    public Room addRoom(Room room) {
        int id = roomIdCounter.getAndIncrement();
        room.setId(id);
        rooms.put(id, room);
        return room;
    }

    public Room updateRoom(int id, Room room) {
        if (!rooms.containsKey(id)) return null;
        room.setId(id);
        rooms.put(id, room);
        return room;
    }

    public boolean deleteRoom(int id) {
        return rooms.remove(id) != null;
    }

    public boolean roomExists(int id) {
        return rooms.containsKey(id);
    }

    // ---------------------------------------------------------------
    // SENSOR CRUD
    // ---------------------------------------------------------------
    public List<Sensor> getAllSensors() {
        return new ArrayList<>(sensors.values());
    }

    public List<Sensor> getSensorsByRoomId(int roomId) {
        return sensors.values().stream()
                .filter(s -> s.getRoomId() == roomId)
                .collect(Collectors.toList());
    }

    public Sensor getSensorById(int id) {
        return sensors.get(id);
    }

    public Sensor addSensor(Sensor sensor) {
        int id = sensorIdCounter.getAndIncrement();
        sensor.setId(id);
        sensors.put(id, sensor);
        return sensor;
    }

    public Sensor updateSensor(int id, Sensor sensor) {
        if (!sensors.containsKey(id)) return null;
        sensor.setId(id);
        sensors.put(id, sensor);
        return sensor;
    }

    public boolean deleteSensor(int id) {
        return sensors.remove(id) != null;
    }

    public boolean sensorExists(int id) {
        return sensors.containsKey(id);
    }

    // ---------------------------------------------------------------
    // READING CRUD
    // ---------------------------------------------------------------
    public List<SensorReading> getReadingsBySensorId(int sensorId) {
        return readings.values().stream()
                .filter(r -> r.getSensorId() == sensorId)
                .collect(Collectors.toList());
    }

    public SensorReading getReadingById(int id) {
        return readings.get(id);
    }

    public SensorReading addReading(SensorReading reading) {
        int id = readingIdCounter.getAndIncrement();
        reading.setId(id);
        // Auto-set timestamp if not provided
        if (reading.getTimestamp() == null || reading.getTimestamp().isBlank()) {
            reading.setTimestamp(java.time.LocalDateTime.now()
                    .format(java.time.format.DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        }
        readings.put(id, reading);
        return reading;
    }

    public boolean deleteReading(int id) {
        return readings.remove(id) != null;
    }
}
