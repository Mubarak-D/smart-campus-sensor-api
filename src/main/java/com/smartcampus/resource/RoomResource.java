package com.smartcampus.resource;

import com.smartcampus.exception.BadRequestException;
import com.smartcampus.exception.ConflictException;
import com.smartcampus.exception.ResourceNotFoundException;
import com.smartcampus.model.Room;
import com.smartcampus.model.Sensor;
import com.smartcampus.storage.DataStore;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Path("/rooms")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RoomResource {

    private final DataStore store = DataStore.getInstance();

    // GET /api/v1/rooms
    @GET
    public Response getAllRooms() {
        List<Room> rooms = store.getAllRooms();
        return Response.ok(rooms).build();
    }

    // GET /api/v1/rooms/{id}
    @GET
    @Path("/{id}")
    public Response getRoom(@PathParam("id") int id) {
        Room room = store.getRoomById(id);
        if (room == null) {
            throw new ResourceNotFoundException("Room with ID " + id + " not found.");
        }
        return Response.ok(room).build();
    }

    // POST /api/v1/rooms
    @POST
    public Response createRoom(Room room) {
        if (room == null || room.getName() == null || room.getName().isBlank()) {
            throw new BadRequestException("Field 'name' is required.");
        }
        if (room.getCapacity() <= 0) {
            throw new BadRequestException("Field 'capacity' must be a positive number.");
        }
        Room created = store.addRoom(room);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    // PUT /api/v1/rooms/{id}
    @PUT
    @Path("/{id}")
    public Response updateRoom(@PathParam("id") int id, Room room) {
        if (!store.roomExists(id)) {
            throw new ResourceNotFoundException("Room with ID " + id + " not found.");
        }
        if (room == null || room.getName() == null || room.getName().isBlank()) {
            throw new BadRequestException("Field 'name' is required.");
        }
        if (room.getCapacity() <= 0) {
            throw new BadRequestException("Field 'capacity' must be a positive number.");
        }
        Room updated = store.updateRoom(id, room);
        return Response.ok(updated).build();
    }

    // DELETE /api/v1/rooms/{id}
    // Block deletion if room still has sensors assigned (409 Conflict)
    @DELETE
    @Path("/{id}")
    public Response deleteRoom(@PathParam("id") int id) {
        if (!store.roomExists(id)) {
            throw new ResourceNotFoundException("Room with ID " + id + " not found.");
        }

        // Check if any sensors are still linked to this room
        List<Sensor> sensors = store.getSensorsByRoomId(id);
        if (!sensors.isEmpty()) {
            throw new ConflictException(
                    "Room with ID " + id + " cannot be deleted because it still has sensors assigned.");
        }

        store.deleteRoom(id);
        return Response.noContent().build();
    }

    // GET /api/v1/rooms/{id}/sensors
    @GET
    @Path("/{id}/sensors")
    public Response getSensorsForRoom(@PathParam("id") int id) {
        if (!store.roomExists(id)) {
            throw new ResourceNotFoundException("Room with ID " + id + " not found.");
        }
        List<Sensor> sensors = store.getSensorsByRoomId(id);
        return Response.ok(sensors).build();
    }
}