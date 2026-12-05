package org.joelson.orienteering.event.service;

import org.joelson.orienteering.common.exception.ElementNotFoundException;
import org.joelson.orienteering.winsplits.dto.EventDTO;
import org.joelson.orienteering.winsplits.service.WinsplitsEventService;
import org.joelson.orienteering.event.dto.Event;
import org.joelson.orienteering.event.entity.EventEntity;
import org.joelson.orienteering.event.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class EventService {

    @Autowired
    WinsplitsEventService winsplitsEventService;

    @Autowired
    EventRepository eventRepository;

    public List<Event> getEvents() {
        List<EventEntity> eventEntities = eventRepository.findAll();
        return eventEntities.stream().map(Event::fromEntity).toList();
    }

    @Transactional
    public Event getEvent(int eventId) {
        Optional<EventEntity> optionalEvent = eventRepository.findById(eventId);
        if (optionalEvent.isPresent()) {
            return Event.fromEntity(optionalEvent.get());
        }

        EventDTO winEvent = winsplitsEventService.getEventData(eventId);
        if (winEvent != null) {
            EventEntity eventEntity = persistEvent(winEvent);
            return Event.fromEntity(eventEntity);
        }
        throw new ElementNotFoundException("Event eventId=" + eventId + " not found.", Map.of("eventId", eventId));
    }

    private EventEntity persistEvent(EventDTO winEvent) {
        EventEntity eventEntity = new EventEntity(winEvent.databaseId(), winEvent.date(), winEvent.name(), winEvent.organizer());
        return eventRepository.save(eventEntity);
    }
}
