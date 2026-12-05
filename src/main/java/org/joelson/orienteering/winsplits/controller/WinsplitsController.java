package org.joelson.orienteering.winsplits.controller;

import org.joelson.orienteering.winsplits.dto.ClassDTO;
import org.joelson.orienteering.winsplits.dto.ClassResultDto;
import org.joelson.orienteering.winsplits.dto.EventDTO;
import org.joelson.orienteering.winsplits.service.WinsplitsClassService;
import org.joelson.orienteering.winsplits.service.WinsplitsEventService;
import org.joelson.orienteering.winsplits.service.WinsplitsEventsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/winsplits")
public class WinsplitsController {

    @Autowired
    WinsplitsEventsService eventsService;

    @Autowired
    WinsplitsEventService eventService;

    @Autowired
    WinsplitsClassService classService;

    @GetMapping(path = "/events")
    public List<EventDTO> getEvents() {
        return eventsService.getEvents();
    }

    @GetMapping(path = "/events/{databaseId}")
    public List<ClassDTO> getEventClasses(@PathVariable int databaseId) {
        return eventService.getEventClasses(databaseId);
    }

    @GetMapping(path = "/events/{databaseId}/{categoryId}")
    public ClassResultDto getParticipants(@PathVariable int databaseId, @PathVariable int categoryId) {
        return classService.getClassParticipants(databaseId, categoryId);
    }
}
