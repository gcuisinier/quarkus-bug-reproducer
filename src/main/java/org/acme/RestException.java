package org.acme;

import jakarta.ws.rs.core.Response;

import java.util.logging.Level;

public class RestException extends RuntimeException{

    public final ErrorMessage errorMessage;


    public final Response.Status status;


    public final Level level;

    public RestException(String code, String message, Response.Status status) {
        this(code, message, status, null, null);
    }

    public RestException(String code, String message, Response.Status status, Level level) {
        this(code, message, status, null, level);
    }

    public RestException(String code, String message, Response.Status status, Throwable cause) {
        this(code, message, status, cause, null);
    }

    public RestException(String code, String message, Response.Status status, Throwable cause, Level level) {
        this(new ErrorMessage(code, message), status, cause, level);
    }

    public RestException(ErrorMessage errorMessage, Response.Status status, Throwable cause, Level level) {
        super(errorMessage.getMessage(), cause);
        this.errorMessage = errorMessage;
        this.status = status;
        this.level = level;
    }

    public ErrorMessage getErrorMessage() {
        return errorMessage;
    }

    public Response.Status getStatus() {
        return status;
    }

    public Level getLevel() {
        return level;
    }
}