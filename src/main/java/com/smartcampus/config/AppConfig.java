package com.smartcampus.config;

import org.glassfish.jersey.jackson.JacksonFeature;
import org.glassfish.jersey.server.ResourceConfig;

import javax.ws.rs.ApplicationPath;

@ApplicationPath("/api/v1")
public class AppConfig extends ResourceConfig {

    public AppConfig() {
        // Scan all classes in com.smartcampus (resources, filters, mappers)
        packages("com.smartcampus");

        // Explicitly register Jackson — required when using maven-shade-plugin
        // because META-INF/services auto-discovery can be lost during jar merging
        register(JacksonFeature.class);
    }
}
