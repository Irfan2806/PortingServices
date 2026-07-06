package com.porting.service;

import com.porting.service.PortingServiceADelegate;

public class PortingServiceSkeleton {

  private final PortingServiceADelegate delegate = new PortingServiceADelegate();

  public PortResponse submitPortRequest(PortRequest portRequest) {

    return delegate.submitPortRequest(portRequest);
  }
}
