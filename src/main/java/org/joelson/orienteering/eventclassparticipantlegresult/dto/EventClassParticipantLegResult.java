package org.joelson.orienteering.eventclassparticipantlegresult.dto;

import org.joelson.orienteering.eventclassparticipantlegresult.entity.EventClassParticipantLegResultEntity;

import java.time.Duration;

public record EventClassParticipantLegResult(int legOrder, Duration legDuration, Duration bomDuration,
        Boolean estimatedLeg, Duration totalDuration, Boolean estimatedTotal) {

    public static EventClassParticipantLegResult fromEntity(EventClassParticipantLegResultEntity entity) {
        return new EventClassParticipantLegResult(entity.getId().getLegOrder(), entity.getLegDuration(),
                entity.getBomDuration(), entity.getEstimatedLeg(), entity.getTotalDuration(),
                entity.getEstimatedTotal());
    }
}
