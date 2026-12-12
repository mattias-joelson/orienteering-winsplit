package org.joelson.orienteering.eventclassparticipantresult.dto;

import org.joelson.orienteering.eventclassparticipantlegresult.dto.EventClassParticipantLegResult;
import org.joelson.orienteering.eventclassparticipantresult.entity.EventClassParticipantResultEntity;

import java.time.Duration;
import java.util.List;

public record EventClassParticipantResult(String status, Integer placement, Duration totalTime,
        List<EventClassParticipantLegResult> legResults) {

    public static EventClassParticipantResult fromEntity(
            EventClassParticipantResultEntity entity, List<EventClassParticipantLegResult> legResults) {
        return new EventClassParticipantResult(entity.getStatus().getStatusString(), entity.getPlacement(),
                entity.getTotalDuration(), legResults);
    }
}
