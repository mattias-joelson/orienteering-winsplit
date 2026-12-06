package org.joelson.orienteering.eventclass.dto;

import org.joelson.orienteering.event.dto.Event;
import org.joelson.orienteering.eventclass.entity.EventClassEntity;

import java.util.List;

public record EventClassResponse(Event event, List<EventClass> eventClasses) {

    public static EventClassResponse fromEntities(Event event, List<EventClassEntity> entities) {
        return new EventClassResponse(event, entities.stream().map(EventClass::fromEntity).toList());
    }
}
