package com.porting.service;

import com.porting.business.PortingServiceAImpl;
import com.porting.service.PortRequest;
import com.porting.service.PortResponse;

public class PortingServiceADelegate {

    private final PortingServiceAImpl service = new PortingServiceAImpl();

    public PortResponse submitPortRequest(PortRequest request) {

        return service.submitPortRequest(request);
    }
}