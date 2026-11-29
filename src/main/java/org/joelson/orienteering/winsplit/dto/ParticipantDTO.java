package org.joelson.orienteering.winsplit.dto;

import java.util.List;

public record ParticipantDTO(String name, String club, List<LegResultDTO> legResults) {
}
