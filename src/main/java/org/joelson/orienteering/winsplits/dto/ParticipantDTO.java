package org.joelson.orienteering.winsplits.dto;

import java.util.List;

public record ParticipantDTO(String name, String club, String pos, String startTime, String finishTime,
        List<LegResultDTO> legResults) {
}
