package org.joelson.orienteering.winsplits.dto;

import java.util.List;

public record ParticipantDTO(String name, String club, List<LegResultDTO> legResults) {
}
