package org.joelson.orienteering.winsplit.dto;

import java.util.List;

public record ClassResultDto(List<LegDTO> legs, List<ParticipantDTO> participants) {
}
