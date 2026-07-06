package com.porting.business;

import org.jboss.logging.Logger;

import org.apache.axis2.client.Options;

import com.porting.client.OperatorNotificationServiceStub;
import com.porting.service.PortRequest;
import com.porting.service.PortResponse;

public class PortingServiceAImpl {

    private static final Logger LOGGER =
            Logger.getLogger(PortingServiceAImpl.class);

    private static final String SERVICE_B_ENDPOINT =
            "http://localhost:8080/axis2/services/OperatorNotificationService";

    public PortResponse submitPortRequest(PortRequest request) {

        LOGGER.info("Received Port Request");
        LOGGER.info("PORT_ID : " + request.getPORT_ID());

        PortResponse response = new PortResponse();

        try {

            OperatorNotificationServiceStub stub =
                    new OperatorNotificationServiceStub(SERVICE_B_ENDPOINT);

            // ----------------TIMEOUT CONFIG----------------
            org.apache.axis2.client.Options options =
                    stub._getServiceClient().getOptions();

            options.setProperty("CONNECTION_TIMEOUT", 3000);
            options.setProperty("SO_TIMEOUT", 5000);

            // ---------------- REQUEST----------------
            OperatorNotificationServiceStub.NotifyOperator notifyRequest =
                    new OperatorNotificationServiceStub.NotifyOperator();

            notifyRequest.setPORT_ID(request.getPORT_ID());
            notifyRequest.setOPERATOR_CODE(request.getDONOR_OPERATOR());
            notifyRequest.setTN(request.getMOBILENUMBER());

            LOGGER.info("Calling OperatorNotificationService for PORT_ID : "
                    + request.getPORT_ID());

            // ----------------SERVICE CALL----------------
            OperatorNotificationServiceStub.NotifyAck notifyAck =
                    stub.notifyOperator(notifyRequest);

            LOGGER.info("Received response from Service B for PORT_ID : "
                    + notifyAck.getPORT_ID());

         // ---------------- SUCCESS RESPONSE ----------------
            response.setPORT_ID(notifyAck.getPORT_ID());
            response.setSTATUS(notifyAck.getStatus());

            if ("ACCEPTED".equalsIgnoreCase(notifyAck.getStatus())) {
                response.setMESSAGE("Port Request Accepted by Operator");
            } else if ("REJECTED".equalsIgnoreCase(notifyAck.getStatus())) {
                response.setMESSAGE("Port Request Rejected by Operator");
            } else {
                response.setMESSAGE("Operator returned status : " + notifyAck.getStatus());
            }
        } catch (Exception e) {

            LOGGER.error("Error while calling Service B", e);

            response.setPORT_ID(request.getPORT_ID());
            response.setSTATUS("FAILED");
            response.setMESSAGE(e.getMessage());
        }

        return response;
    }
}