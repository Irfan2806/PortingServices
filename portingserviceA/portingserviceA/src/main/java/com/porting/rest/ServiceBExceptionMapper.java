package com.porting.rest;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

@Provider
public class ServiceBExceptionMapper implements ExceptionMapper<ServiceBException> {
    @Override
    public Response toResponse(ServiceBException ex) {

        ErrorResponse error = new ErrorResponse(
                502,
                "Bad Gateway",
                ex.getMessage());

        return Response.status(502)
                .entity(error)
                .build();
    }
}