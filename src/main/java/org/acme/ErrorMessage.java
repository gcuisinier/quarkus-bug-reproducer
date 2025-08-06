package org.acme;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

public class ErrorMessage implements Serializable {

    private String code;
    private String message;

    public ErrorMessage() {
        code = UUID.randomUUID().toString();
        message = "";
    }

    public ErrorMessage(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
