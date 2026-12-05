package org.joelson.orienteering.event.controller;

import org.joelson.orienteering.event.dto.Event;
import org.joelson.orienteering.event.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping(path = "/v1/events")
public class EventsController {

    @Autowired
    EventService eventService;

    @GetMapping(path = "/{eventId}")
    public Event getEvent(@PathVariable int eventId) {
        return eventService.getEvent(eventId);
    }

    @GetMapping(path = "")
    public List<Event> getEvents() {
        return eventService.getEvents();
    }
}
