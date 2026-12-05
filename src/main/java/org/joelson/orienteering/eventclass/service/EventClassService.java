package org.joelson.orienteering.eventclass.service;

import org.joelson.orienteering.common.exception.ElementNotFoundException;
import org.joelson.orienteering.event.entity.EventEntity;
import org.joelson.orienteering.event.repository.EventRepository;
import org.joelson.orienteering.eventclass.dto.EventClassResponse;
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
    private List<EventClassEntity> getAllEventClasses(int eventId) {
        List<EventClassEntity> eventClassEntities = eventClassRepository.findAllByEventId(eventId);
        if (!eventClassEntities.isEmpty()) {
            return eventClassEntities;
        }

        List<ClassDTO> classDTOS = winsplitsEventService.getEventClasses(eventId);
        if (!classDTOS.isEmpty()) {
            List<EventClassEntity> entities = new ArrayList<>();
            for (ClassDTO classDTO : classDTOS) {
                entities.add(persistEventClass(classDTO));
            }
            return entities;
        }
        throw new ElementNotFoundException("Event class eventId=" + eventId + " not found.",
                Map.of("eventId", eventId));
    }

    public EventClassResponse getEventClasses(int eventId) {
        return EventClassResponse.fromEntities(getAllEventClasses(eventId));
    }

    public EventClassResponse getEventClass(int eventId, int eventClassId) {
        Optional<EventClassEntity> optionalEventClassEntity = eventClassRepository.findById(
                new EventClassId(eventId, eventClassId));
        if (optionalEventClassEntity.isPresent()) {
            return EventClassResponse.fromEntities(List.of(optionalEventClassEntity.get()));
        }
        List<EventClassEntity> eventClasses = getAllEventClasses(eventId);
        for (EventClassEntity eventClass : eventClasses) {
            if (eventClass.getEventClassId().getEventClassId() == eventClassId) {
                return EventClassResponse.fromEntities(List.of(eventClass));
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
