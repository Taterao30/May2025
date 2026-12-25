package com.oauth2.api.resource.exception;

public class InvalidClientException extends RuntimeException {

    public InvalidClientException() {
        super("Client authentication failed.");
    }
}