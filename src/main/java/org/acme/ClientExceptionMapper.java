package org.acme;

import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.ext.ResponseExceptionMapper;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ClientExceptionMapper implements ResponseExceptionMapper<RestException> {



    @Override
    public RestException toThrowable(Response response) {
        int statusInt=response.getStatus();
        Response.Status status= Response.Status.fromStatusCode(statusInt);
        ErrorMessage error=null;
        String rawEntity = "";
        try{
            //necessary to read the entity potentially multiple times
            response.bufferEntity();
            error=response.readEntity(ErrorMessage.class);



        }catch(Exception e){
            System.out.println("Not a ErrorMessage Json entity");
        }
        if(error!=null){
            return new RestException(error.getCode(), error.getMessage(), status);
        }
        else{

            //read body as string if ProcessingException has been raised
            String msg="";
            try {
                msg = response.readEntity(String.class);
            }
            catch(Exception e){ //NOSONAR
                //no message to read, no exception to throw
                if(e.getCause() instanceof IOException && e.getCause().getMessage().equals("Stream is closed")){
                    System.out.printf("Unable to read entity twice");
                    msg = "Regression : Unable to read entity twice";
                }
            }
            return new RestException("UNKNOWN", msg, status);
        }
    }

}
