package com.porting.rest.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RestPortRequest {

    @JsonProperty("PORT_ID")
    private String portId;

    @JsonProperty("MOBILENUMBER")
    private String mobileNumber;

    @JsonProperty("DONOR_OPERATOR")
    private String donorOperator;

    @JsonProperty("RECIPIENT_OPERATOR")
    private String recipientOperator;

    public String getPortId() {
        return portId;
    }

    public void setPortId(String portId) {
        this.portId = portId;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getDonorOperator() {
        return donorOperator;
    }

    public void setDonorOperator(String donorOperator) {
        this.donorOperator = donorOperator;
    }

    public String getRecipientOperator() {
        return recipientOperator;
    }

    public void setRecipientOperator(String recipientOperator) {
        this.recipientOperator = recipientOperator;
    }
}