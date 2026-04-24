package com.smartcampus.model;

public class Sensor {

    private int id;
    private int roomId;
    private String type;     // TEMPERATURE, HUMIDITY, CO2, MOTION, LIGHT
    private String status;   // ACTIVE, INACTIVE, FAULTY
    private String location; // Position within the room

    public Sensor() {}

    public Sensor(int id, int roomId, String type, String status, String location) {
        this.id = id;
        this.roomId = roomId;
        this.type = type;
        this.status = status;
        this.location = location;
    }

    public int getId()                   { return id; }
    public void setId(int id)            { this.id = id; }

    public int getRoomId()               { return roomId; }
    public void setRoomId(int roomId)    { this.roomId = roomId; }

    public String getType()              { return type; }
    public void setType(String type)     { this.type = type; }

    public String getStatus()            { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getLocation()                  { return location; }
    public void setLocation(String location)     { this.location = location; }
}
