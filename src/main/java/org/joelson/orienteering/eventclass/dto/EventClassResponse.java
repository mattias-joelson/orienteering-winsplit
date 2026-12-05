package org.joelson.orienteering.eventclass.dto;

import org.joelson.orienteering.event.dto.Event;
import org.joelson.orienteering.eventclass.entity.EventClassEntity;

import java.util.List;

public record EventClassResponse(Event event, List<EventClass> eventClasses) {

    public static EventClassResponse fromEntities(List<EventClassEntity> entities) {
        return new EventClassResponse(Event.fromEntity(entities.getFirst().getEvent()),
                entities.stream().map(EventClass::fromEntity).toList());
    }
}
