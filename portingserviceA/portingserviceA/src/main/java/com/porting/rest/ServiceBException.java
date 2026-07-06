package com.porting.rest;

public class ServiceBException extends RuntimeException {

    public ServiceBException(String message) {
        super(message);
    }

    public ServiceBException(String message, Throwable cause) {
        super(message, cause);
    }
}