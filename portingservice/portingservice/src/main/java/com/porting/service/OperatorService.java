package com.porting.service;
import org.jboss.logging.Logger;
import org.apache.axis2.AxisFault;

public class OperatorService {

    private static final Logger logger =
            Logger.getLogger(OperatorService.class);

    public com.porting.service.NotifyAck notifyOperator(
            com.porting.service.NotifyOperator req) throws AxisFault {

        String portId = req.getPORT_ID();
        String operatorCode = req.getOPERATOR_CODE();
        String tn = req.getTN();

        logger.info("NotifyOperator received");
        logger.info("PORT_ID=" + portId);
        logger.info("OPERATOR_CODE=" + operatorCode);
        logger.info("TN=" + tn);
        
        if (portId == null || portId.trim().isEmpty()) {
            logger.error("Missing PORT_ID");
            throw new AxisFault("INVALID_PORT_ID");
        }

        if (!isValidOperator(operatorCode)) {
            logger.error("UNKNOWN_OPERATOR:"+ operatorCode);
            throw new AxisFault("UNKNOWN_OPERATOR: " + operatorCode);
        }

        com.porting.service.NotifyAck ack =
                new com.porting.service.NotifyAck();

        ack.setPORT_ID(portId);
        ack.setStatus("ACCEPTED");

        logger.info("NotifyOperator SUCCESS for PORT_ID="+ portId);

        return ack;
    }
    private boolean isValidOperator(String code) {
        if (code == null) return false;

        return switch (code.trim().toUpperCase()) {
            case "AIRTEL", "JIO", "VI" -> true;
            default -> false;
        };
    }
}