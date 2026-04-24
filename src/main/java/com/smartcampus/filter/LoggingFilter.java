package com.smartcampus.filter;

import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.container.ContainerResponseContext;
import javax.ws.rs.container.ContainerResponseFilter;
import javax.ws.rs.ext.Provider;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.logging.Logger;

/**
 * Logs every HTTP request and response:
 *   --> METHOD URI
 *   <-- STATUS URI (elapsed ms)
 */
@Provider
public class LoggingFilter
        implements ContainerRequestFilter, ContainerResponseFilter {

    private static final Logger LOG = Logger.getLogger(LoggingFilter.class.getName());
    private static final String START_TIME = "REQUEST_START_MS";

    @Override
    public void filter(ContainerRequestContext req) throws IOException {
        req.setProperty(START_TIME, System.currentTimeMillis());
        String ts = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        LOG.info(String.format("[%s] --> %s %s",
                ts,
                req.getMethod(),
                req.getUriInfo().getRequestUri()));
    }

    @Override
    public void filter(ContainerRequestContext req,
                       ContainerResponseContext res) throws IOException {
        Long start   = (Long) req.getProperty(START_TIME);
        long elapsed = (start != null) ? System.currentTimeMillis() - start : -1;
        String ts    = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        LOG.info(String.format("[%s] <-- %d %s (%d ms)",
                ts,
                res.getStatus(),
                req.getUriInfo().getRequestUri(),
                elapsed));
    }
}
