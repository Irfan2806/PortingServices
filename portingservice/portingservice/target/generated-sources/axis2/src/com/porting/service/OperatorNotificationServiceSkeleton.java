/**
 * OperatorNotificationServiceSkeleton.java
 *
 * <p>This file was auto-generated from WSDL by the Apache Axis2 version: 1.8.2 Modified to delegate
 * business processing.
 */
package com.porting.service;

/** OperatorNotificationServiceSkeleton java skeleton for the Axis2 Service */
public class OperatorNotificationServiceSkeleton {

  // Delegate Layer
  private final OperatorServiceDelegate delegate = new OperatorServiceDelegate();

  /**
   * Auto generated method signature
   *
   * @param notifyOperator
   * @return NotifyAck
   */
  public NotifyAck notifyOperator(NotifyOperator notifyOperator) {

    try {

      return delegate.notifyOperator(notifyOperator);

    } catch (org.apache.axis2.AxisFault e) {

      throw new RuntimeException(e);
    }
  }
}
