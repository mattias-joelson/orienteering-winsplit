package org.joelson.orienteering.eventclassparticipantresult.dto;

public enum EventClassParticipantStatus {

    OK("ok"), MISPUNCHED("mp"), DID_NOT_FINISH("dnf");

    private final String statusString;

    EventClassParticipantStatus(String statusString) {
        this.statusString = statusString;
    }

    public String getStatusString() {
        return statusString;
    }
}
