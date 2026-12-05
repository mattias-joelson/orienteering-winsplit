package org.joelson.orienteering.eventclass.controller;

import org.joelson.orienteering.eventclass.dto.EventClass;
import org.joelson.orienteering.eventclass.service.EventClassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/v1/event-classes")
public class EventClassesController {

    @Autowired
    EventClassService eventClassService;

    @GetMapping(path = "/{eventId}")
    public List<EventClass> getEventClasses(@PathVariable int eventId) {
        return eventClassService.getEventClasses(eventId);
    }

    @GetMapping(path = "/{eventId}/{eventClassId}")
    public EventClass getEventClass(@PathVariable int eventId, @PathVariable int eventClassId) {
        return eventClassService.getEventClass(eventId, eventClassId);
    }
}
