package org.joelson.orienteering.eventclass.dto;

import org.joelson.orienteering.event.dto.Event;
import org.joelson.orienteering.eventclass.entity.EventClassEntity;

public record EventClass(Event event, int classId, String name) {

    public static EventClass fromEntity(EventClassEntity entity) {
        return new EventClass(Event.fromEntity(entity.getEvent()), entity.getEventClassId().getEventClassId(),
                entity.getName());
    }
}
