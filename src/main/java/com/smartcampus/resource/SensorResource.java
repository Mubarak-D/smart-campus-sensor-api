package com.smartcampus.resource;

import com.smartcampus.exception.BadRequestException;
import com.smartcampus.exception.ResourceNotFoundException;
import com.smartcampus.model.Sensor;
import com.smartcampus.storage.DataStore;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;
import java.util.stream.Collectors;

@Path("/sensors")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SensorResource {

    private final DataStore store = DataStore.getInstance();

    // GET /api/v1/sensors with optional ?type=CO2 filtering
    @GET
    public Response getAllSensors(@QueryParam("type") String type) {
        List<Sensor> sensors = store.getAllSensors();
        
        // Filter by type if query parameter provided
        if (type != null && !type.isBlank()) {
            sensors = sensors.stream()
                    .filter(s -> s.getType() != null && s.getType().equalsIgnoreCase(type))
                    .collect(Collectors.toList());
        }
        
        return Response.ok(sensors).build();
    }

    // GET /api/v1/sensors/{id}
    @GET
    @Path("/{id}")
    public Response getSensor(@PathParam("id") int id) {
        Sensor sensor = store.getSensorById(id);
        if (sensor == null) {
            throw new ResourceNotFoundException("Sensor with ID " + id + " not found.");
        }
        return Response.ok(sensor).build();
    }

    // POST /api/v1/sensors - validate type and roomId exists
    @POST
    public Response createSensor(Sensor sensor) {
        if (sensor == null || sensor.getType() == null || sensor.getType().isBlank()) {
            throw new BadRequestException("Field 'type' is required.");
        }
        if (!store.roomExists(sensor.getRoomId())) {
            throw new ResourceNotFoundException(
                    "Room with ID " + sensor.getRoomId() + " not found. Cannot create sensor.");
        }
        Sensor created = store.addSensor(sensor);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    // PUT /api/v1/sensors/{id}
    @PUT
    @Path("/{id}")
    public Response updateSensor(@PathParam("id") int id, Sensor sensor) {
        if (!store.sensorExists(id)) {
            throw new ResourceNotFoundException("Sensor with ID " + id + " not found.");
        }
        if (sensor == null || sensor.getType() == null || sensor.getType().isBlank()) {
            throw new BadRequestException("Field 'type' is required.");
        }
        Sensor updated = store.updateSensor(id, sensor);
        return Response.ok(updated).build();
    }

    // DELETE /api/v1/sensors/{id}
    @DELETE
    @Path("/{id}")
    public Response deleteSensor(@PathParam("id") int id) {
        if (!store.deleteSensor(id)) {
            throw new ResourceNotFoundException("Sensor with ID " + id + " not found.");
        }
        return Response.noContent().build();
    }

    // Sub-resource locator → delegates /sensors/{id}/readings to ReadingResource
    @Path("/{id}/readings")
    public ReadingResource getReadingResource(@PathParam("id") int sensorId) {
        if (!store.sensorExists(sensorId)) {
            throw new ResourceNotFoundException("Sensor with ID " + sensorId + " not found.");
        }
        return new ReadingResource(sensorId);
    }
}