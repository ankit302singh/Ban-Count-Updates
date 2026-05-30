package com.company.whatsappbantracker.dto;

import com.company.whatsappbantracker.enums.Status;

public class FinalStatusUpdateRequest {

    private Status finalStatus;

    public Status getFinalStatus() {
        return finalStatus;
    }

    public void setFinalStatus(Status finalStatus) {
        this.finalStatus = finalStatus;
    }
}