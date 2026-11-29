package org.joelson.orienteering.event.service;

import org.joelson.orienteering.winsplit.dto.EventDTO;
import org.joelson.orienteering.winsplit.service.WinsplitEventService;
import org.joelson.orienteering.event.dto.Event;
import org.joelson.orienteering.event.entity.EventEntity;
import org.joelson.orienteering.event.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EventService {

    @Autowired
    WinsplitEventService winsplitEventService;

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

        EventDTO winEvent = winsplitEventService.getEventData(eventId);
        if (winEvent != null) {
            EventEntity eventEntity = persistEvent(eventId, winEvent);
            return Event.fromEntity(eventEntity);
        }
        return null;
    }

    private EventEntity persistEvent(int eventId, EventDTO winEvent) {
        EventEntity eventEntity = new EventEntity(eventId, winEvent.date(), winEvent.name(), winEvent.organizer());
        return eventRepository.save(eventEntity);
    }
}
