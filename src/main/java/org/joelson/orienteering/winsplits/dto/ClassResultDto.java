package org.joelson.orienteering.winsplits.dto;

import java.util.List;

public record ClassResultDto(List<LegDTO> legs, List<ParticipantDTO> participants) {
}
