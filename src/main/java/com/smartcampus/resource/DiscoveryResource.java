package com.smartcampus.resource;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.*;

@Path("/")
public class DiscoveryResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response discover() {
        Map<String, Object> info = new LinkedHashMap<>();
        info.put("api",      "Smart Campus API");
        info.put("version",  "1.0");
        info.put("status",   "running");
        info.put("basePath", "/api/v1");

        List<Map<String, String>> endpoints = new ArrayList<>();
        add(endpoints, "GET",    "/api/v1/",                            "API discovery");
        add(endpoints, "GET",    "/api/v1/rooms",                       "List all rooms");
        add(endpoints, "POST",   "/api/v1/rooms",                       "Create a room");
        add(endpoints, "GET",    "/api/v1/rooms/{id}",                  "Get room by ID");
        add(endpoints, "PUT",    "/api/v1/rooms/{id}",                  "Update room");
        add(endpoints, "DELETE", "/api/v1/rooms/{id}",                  "Delete room");
        add(endpoints, "GET",    "/api/v1/rooms/{id}/sensors",          "Sensors in a room");
        add(endpoints, "GET",    "/api/v1/sensors",                     "List all sensors");
        add(endpoints, "POST",   "/api/v1/sensors",                     "Create a sensor");
        add(endpoints, "GET",    "/api/v1/sensors/{id}",                "Get sensor by ID");
        add(endpoints, "PUT",    "/api/v1/sensors/{id}",                "Update sensor");
        add(endpoints, "DELETE", "/api/v1/sensors/{id}",                "Delete sensor");
        add(endpoints, "GET",    "/api/v1/sensors/{id}/readings",       "List readings");
        add(endpoints, "POST",   "/api/v1/sensors/{id}/readings",       "Add a reading");
        add(endpoints, "GET",    "/api/v1/sensors/{id}/readings/{rid}", "Get reading by ID");
        add(endpoints, "DELETE", "/api/v1/sensors/{id}/readings/{rid}", "Delete reading");

        info.put("endpoints", endpoints);
        return Response.ok(info).build();
    }

    private void add(List<Map<String, String>> list, String method, String path, String desc) {
        Map<String, String> ep = new LinkedHashMap<>();
        ep.put("method",      method);
        ep.put("path",        path);
        ep.put("description", desc);
        list.add(ep);
    }
}
