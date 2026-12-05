package org.joelson.orienteering.eventclass.service;

import org.joelson.orienteering.common.exception.ElementNotFoundException;
import org.joelson.orienteering.event.entity.EventEntity;
import org.joelson.orienteering.event.repository.EventRepository;
import org.joelson.orienteering.eventclass.dto.EventClass;
import org.joelson.orienteering.eventclass.entity.EventClassEntity;
import org.joelson.orienteering.eventclass.entity.EventClassId;
import org.joelson.orienteering.eventclass.repository.EventClassRepository;
import org.joelson.orienteering.winsplits.dto.ClassDTO;
import org.joelson.orienteering.winsplits.service.WinsplitsEventService;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class EventClassService {

    @Autowired
    WinsplitsEventService winsplitsEventService;

    @Autowired
    EventRepository eventRepository;

    @Autowired
    EventClassRepository eventClassRepository;

    @Transactional
    public List<EventClass> getEventClasses(int eventId) {
        List<EventClassEntity> eventClassEntities = eventClassRepository.findAllByEventId(eventId);
        if (!eventClassEntities.isEmpty()) {
            return eventClassEntities.stream().map(EventClass::fromEntity).toList();
        }

        List<ClassDTO> classDTOS = winsplitsEventService.getEventClasses(eventId);
        if (!classDTOS.isEmpty()) {
            List<EventClass> eventClasses = new ArrayList<>();
            for (ClassDTO classDTO : classDTOS) {
                EventClassEntity entity = persistEventClass(classDTO);
                eventClasses.add(EventClass.fromEntity(entity));
            }
            return eventClasses;
        }
        throw new ElementNotFoundException("Event class eventId=" + eventId + " not found.",
                Map.of("eventId", eventId));
    }

    public EventClass getEventClass(int eventId, int eventClassId) {
        Optional<EventClassEntity> eventClassEntity = eventClassRepository.findById(
                new EventClassId(eventId, eventClassId));
        if (eventClassEntity.isPresent()) {
            return EventClass.fromEntity(eventClassEntity.get());
        }
        List<EventClass> eventClasses = getEventClasses(eventId);
        for (EventClass eventClass : eventClasses) {
            if (eventClass.classId() == eventClassId) {
                return eventClass;
            }
        }
        throw new ElementNotFoundException(
                "Event class eventId=" + eventId + ", eventClassId=" + eventClassId + " not found.",
                Map.of("eventId", eventId, "eventClassId", eventClassId));
    }

    private @NonNull EventClassEntity persistEventClass(ClassDTO classDTO) {
        EventEntity eventEntity = eventRepository.findById(classDTO.databaseId()).orElseThrow();
        EventClassEntity entity = new EventClassEntity(new EventClassId(classDTO.databaseId(), classDTO.categoryId()),
                eventEntity, classDTO.name());
        return eventClassRepository.save(entity);
    }
}
