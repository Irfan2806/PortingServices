package com.porting.rest.dto;

public class RestPortResponse {

    private String PORT_ID;
    private String STATUS;
    private String MESSAGE;

    public String getPORT_ID() {
        return PORT_ID;
    }

    public void setPORT_ID(String PORT_ID) {
        this.PORT_ID = PORT_ID;
    }

    public String getSTATUS() {
        return STATUS;
    }

    public void setSTATUS(String STATUS) {
        this.STATUS = STATUS;
    }

    public String getMESSAGE() {
        return MESSAGE;
    }

    public void setMESSAGE(String MESSAGE) {
        this.MESSAGE = MESSAGE;
    }
}