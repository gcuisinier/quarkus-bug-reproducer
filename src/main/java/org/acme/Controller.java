package org.acme;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/test")
@ApplicationScoped
public class Controller {

    @Produces(MediaType.APPLICATION_JSON)
    @Path("/withCause")
    @GET
    public Response throwExceptionWithCause() {
        try {
            throw new RuntimeException("ROOT_CAUSE_MESSAGE");
        } catch(Exception e){
            throw new RestException("RANDOM_EXCEPTION", e.getMessage(), Response.Status.NOT_FOUND, e);
        }
    }

    @Produces(MediaType.APPLICATION_JSON)
    @Path("/500StringBody")
    @GET
    public Response throwException500WithStringBody() {
        return Response.serverError().entity("UNMANAGED ERROR RETURNING STRING").build();
    }

}
