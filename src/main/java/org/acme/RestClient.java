package org.acme;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.annotation.RegisterProvider;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/test")
@RegisterRestClient(configKey = "testclient")
@RegisterProvider(value = ClientExceptionMapper.class)
public interface RestClient {

    @Produces(MediaType.APPLICATION_JSON)
    @Path("/500StringBody")
    @GET
    public Response throwException500WithStringBody();

    @Produces(MediaType.APPLICATION_JSON)
    @Path("/withCause")
    @GET
    public Response throwExceptionWithCause();
}
