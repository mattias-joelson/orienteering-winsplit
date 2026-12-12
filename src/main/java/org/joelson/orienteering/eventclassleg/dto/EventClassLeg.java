package org.joelson.orienteering.eventclassleg.dto;

import org.joelson.orienteering.eventclassleg.entity.EventClassLegEntity;

public record EventClassLeg(int legOrder, int startControl, int endControl) {

    public static EventClassLeg fromEntity(EventClassLegEntity entity) {
        return new EventClassLeg(entity.getId().getLegOrder(), entity.getStartControl(), entity.getEndControl());
    }
}
