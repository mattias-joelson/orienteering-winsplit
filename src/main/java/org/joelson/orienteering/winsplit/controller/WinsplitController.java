package org.joelson.orienteering.winsplit.controller;

import org.joelson.orienteering.winsplit.dto.ClassDTO;
import org.joelson.orienteering.winsplit.dto.ClassResultDto;
import org.joelson.orienteering.winsplit.dto.EventDTO;
import org.joelson.orienteering.winsplit.service.WinsplitClassService;
import org.joelson.orienteering.winsplit.service.WinsplitEventService;
import org.joelson.orienteering.winsplit.service.WinsplitEventsService;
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

    @Autowired
    WinsplitClassService classService;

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
