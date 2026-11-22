package org.joelson.orienteering.api.model;

import java.util.List;

public record ParticipantDTO(String name, String club, List<LegResultDTO> legResults) {
}
