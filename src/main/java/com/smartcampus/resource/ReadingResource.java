package com.smartcampus.resource;

import com.smartcampus.exception.BadRequestException;
import com.smartcampus.exception.ResourceNotFoundException;
import com.smartcampus.model.Sensor;
import com.smartcampus.model.SensorReading;
import com.smartcampus.storage.DataStore;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

/**
 * Sub-resource for sensor readings.
 * Reached via SensorResource's sub-resource locator:
 *   GET/POST  /api/v1/sensors/{id}/readings
 *   GET/DELETE /api/v1/sensors/{id}/readings/{rid}
 *
 * No @Path at class level — JAX-RS resolves path from parent.
 */
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ReadingResource {

    private final int sensorId;
    private final DataStore store = DataStore.getInstance();

    public ReadingResource(int sensorId) {
        this.sensorId = sensorId;
    }

    // GET /api/v1/sensors/{id}/readings
    @GET
    public Response getAllReadings() {
        List<SensorReading> readings = store.getReadingsBySensorId(sensorId);
        return Response.ok(readings).build();
    }

    // GET /api/v1/sensors/{id}/readings/{rid}
    @GET
    @Path("/{rid}")
    public Response getReading(@PathParam("rid") int rid) {
        SensorReading reading = store.getReadingById(rid);
        if (reading == null || reading.getSensorId() != sensorId) {
            throw new ResourceNotFoundException(
                    "Reading with ID " + rid + " not found for sensor " + sensorId + ".");
        }
        return Response.ok(reading).build();
    }

    // POST /api/v1/sensors/{id}/readings
    // Blocks new readings if sensor is in MAINTENANCE (403 Forbidden)
    @POST
    public Response addReading(SensorReading reading) {
        if (reading == null) {
            throw new BadRequestException("Request body is required.");
        }
        if (reading.getUnit() == null || reading.getUnit().isBlank()) {
            throw new BadRequestException("Field 'unit' is required.");
        }

        Sensor sensor = store.getSensorById(sensorId);
        if (sensor == null) {
            throw new ResourceNotFoundException(
                    "Sensor with ID " + sensorId + " not found.");
        }

        // Block reading if sensor is under maintenance
        if ("MAINTENANCE".equalsIgnoreCase(sensor.getStatus())) {
            throw new javax.ws.rs.ForbiddenException(
                    "Sensor is in MAINTENANCE and cannot accept new readings.");
        }

        reading.setSensorId(sensorId);
        SensorReading created = store.addReading(reading);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    // DELETE /api/v1/sensors/{id}/readings/{rid}
    @DELETE
    @Path("/{rid}")
    public Response deleteReading(@PathParam("rid") int rid) {
        SensorReading reading = store.getReadingById(rid);
        if (reading == null || reading.getSensorId() != sensorId) {
            throw new ResourceNotFoundException(
                    "Reading with ID " + rid + " not found for sensor " + sensorId + ".");
        }
        store.deleteReading(rid);
        return Response.noContent().build();
    }
}