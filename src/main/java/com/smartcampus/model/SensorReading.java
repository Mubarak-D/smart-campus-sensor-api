package com.smartcampus.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SensorReading {

    private int id;
    private int sensorId;
    private double value;
    private String unit;      // e.g. "°C", "%", "ppm", "lux"
    private String timestamp; // ISO-8601, auto-set on creation

    public SensorReading() {}

    public SensorReading(int id, int sensorId, double value, String unit) {
        this.id = id;
        this.sensorId = sensorId;
        this.value = value;
        this.unit = unit;
        this.timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
    }

    public int getId()                       { return id; }
    public void setId(int id)                { this.id = id; }

    public int getSensorId()                 { return sensorId; }
    public void setSensorId(int sensorId)    { this.sensorId = sensorId; }

    public double getValue()                 { return value; }
    public void setValue(double value)       { this.value = value; }

    public String getUnit()                  { return unit; }
    public void setUnit(String unit)         { this.unit = unit; }

    public String getTimestamp()             { return timestamp; }
    public void setTimestamp(String timestamp){ this.timestamp = timestamp; }
}
