package org.acme;

import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

@io.quarkus.test.junit.QuarkusTest
public class QuarkusTest {

    @RestClient
    org.acme.RestClient client;

    @Test
    public void testFormattedResponse(){
        try {
            client.throwExceptionWithCause();
            fail("should have thrown an exception");
        }catch (RestException e){
            assertEquals(404,e.getStatus().getStatusCode());
            assertEquals("ROOT_CAUSE_MESSAGE", e.getMessage());
            ErrorMessage msg=e.getErrorMessage();
            assertEquals("RANDOM_EXCEPTION", msg.getCode());
        }
    }

    @Test
    public void testStringResponse(){
        try {
            client.throwException500WithStringBody();
            fail("should have thrown an exception");
        }catch (RestException e){
            assertEquals(500,e.getStatus().getStatusCode());
            assertEquals("UNMANAGED ERROR RETURNING STRING", e.getMessage());
            ErrorMessage msg=e.getErrorMessage();
            assertEquals("UNKNOWN", msg.getCode());
        }
    }
}
