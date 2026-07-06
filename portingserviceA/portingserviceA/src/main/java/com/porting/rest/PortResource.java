package com.porting.rest;

import javax.ws.rs.BadRequestException;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import com.porting.rest.dto.RestPortRequest;
import com.porting.rest.dto.RestPortResponse;

import com.porting.service.PortRequest;
import com.porting.service.PortResponse;
import com.porting.service.PortingServiceADelegate;

@Path("/ports")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@Tag(name = "Porting Service", description = "Operations for Mobile Number Portability")
public class PortResource {

    private final PortingServiceADelegate delegate = new PortingServiceADelegate();

    @POST
    @Operation(
            summary = "Submit Port Request",
            description = "Calls Service B over SOAP and returns the result")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Port Request Submitted"),
            @ApiResponse(responseCode = "400", description = "Invalid Request"),
            @ApiResponse(responseCode = "502", description = "Service B Unavailable")
    })
    public Response submitPortRequest(RestPortRequest request) {

        if (request == null) {
            throw new BadRequestException("Request body cannot be empty.");
        }

        // Convert REST DTO -> SOAP Request
        PortRequest soapRequest = new PortRequest();
        soapRequest.setPORT_ID(request.getPortId());
        soapRequest.setMOBILENUMBER(request.getMobileNumber());
        soapRequest.setDONOR_OPERATOR(request.getDonorOperator());
        soapRequest.setRECIPIENT_OPERATOR(request.getRecipientOperator());

        // Call existing SOAP business logic
        PortResponse soapResponse = delegate.submitPortRequest(soapRequest);

        if ("FAILED".equalsIgnoreCase(soapResponse.getSTATUS())) {
            throw new ServiceBException(soapResponse.getMESSAGE());
        }

        // Convert SOAP Response -> REST DTO
        RestPortResponse restResponse = new RestPortResponse();
        restResponse.setPORT_ID(soapResponse.getPORT_ID());
        restResponse.setSTATUS(soapResponse.getSTATUS());
        restResponse.setMESSAGE(soapResponse.getMESSAGE());

        return Response.status(Response.Status.CREATED)
                .entity(restResponse)
                .build();
    }
}