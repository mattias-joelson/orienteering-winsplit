package org.joelson.orienteering.api.model;

import java.util.List;

public record ClassResultDto(List<LegDTO> legs, List<ParticipantDTO> participants) {
}
