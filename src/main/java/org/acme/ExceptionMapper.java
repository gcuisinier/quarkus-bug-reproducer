package org.acme;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.Provider;

import java.util.Optional;
import java.util.logging.Level;

@Provider
public class ExceptionMapper implements jakarta.ws.rs.ext.ExceptionMapper<RestException> {



    @Override
    public Response toResponse(RestException e) {
        // If level is empty, set SEVERE if status code >= 500, WARNING otherwise
        Level level = Optional.ofNullable(e.level).orElseGet(() -> {
            if (e.status.getStatusCode() >= 500) return Level.SEVERE;
            return Level.WARNING;
        });


        return Response
                .status(e.status)
                .entity(e.errorMessage)
                .type(MediaType.APPLICATION_JSON_TYPE)
                .build();
    }
}
