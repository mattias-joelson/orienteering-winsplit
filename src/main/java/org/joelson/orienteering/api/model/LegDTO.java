package org.joelson.orienteering.api.model;

public record LegDTO(int fromControl, int toControl) {

    public static final int START_OR_FINISH_CONTROL = 0;
}
