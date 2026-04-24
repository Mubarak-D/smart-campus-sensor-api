package com.smartcampus.exception;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Standard error response body returned by all exception mappers.
 */
public class ErrorResponse {

    private int    status;
    private String error;
    private String message;
    private String timestamp;

    public ErrorResponse(int status, String error, String message) {
        this.status    = status;
        this.error     = error;
        this.message   = message;
        this.timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
    }

    public int    getStatus()    { return status; }
    public String getError()     { return error; }
    public String getMessage()   { return message; }
    public String getTimestamp() { return timestamp; }
}
