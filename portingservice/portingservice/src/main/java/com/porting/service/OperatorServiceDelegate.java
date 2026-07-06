package com.porting.service;

import org.apache.axis2.AxisFault;

public class OperatorServiceDelegate {

    private final OperatorService service = new OperatorService();

    public NotifyAck notifyOperator(NotifyOperator req) throws AxisFault {
        return service.notifyOperator(req);
    }
}