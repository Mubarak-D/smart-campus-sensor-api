package com.smartcampus.mapper;

import com.smartcampus.exception.ErrorResponse;

import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

@Provider
public class GenericExceptionMapper implements ExceptionMapper<Throwable> {

    @Override
    public Response toResponse(Throwable ex) {
        // Do not intercept Jersey's own HTTP exceptions (like 404 Not Found)
        if (ex instanceof WebApplicationException) {
            return ((WebApplicationException) ex).getResponse();
        }

        ex.printStackTrace(); // visible in console during dev/viva
        ErrorResponse body = new ErrorResponse(
                500, "Internal Server Error", "An unexpected error occurred: " + ex.getMessage());
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(body)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}
