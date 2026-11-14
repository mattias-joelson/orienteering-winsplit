package org.joelson.orienteering.api.controller;

import org.joelson.orienteering.api.model.ClassDTO;
import org.joelson.orienteering.api.model.EventDTO;
import org.joelson.orienteering.api.service.WinsplitEventService;
import org.joelson.orienteering.api.service.WinsplitEventsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/winsplit")
public class WinsplitController {

    @Autowired
    WinsplitEventsService eventsService;

    @Autowired
    WinsplitEventService eventService;

    @GetMapping(path = "/events")
    public List<EventDTO> getEvents() {
        return eventsService.getEvents();
    }

    @GetMapping(path = "/event/{databaseId}")
    public List<ClassDTO> getEventClasses(@PathVariable int databaseId) {
        return eventService.getEventClasses(databaseId);
    }
}
