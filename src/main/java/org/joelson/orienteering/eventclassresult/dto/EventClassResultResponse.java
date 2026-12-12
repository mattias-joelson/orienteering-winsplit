package org.joelson.orienteering.eventclassresult.dto;

import org.joelson.orienteering.event.dto.Event;
import org.joelson.orienteering.eventclass.dto.EventClass;
import org.joelson.orienteering.eventclassleg.dto.EventClassLeg;
import org.joelson.orienteering.eventclassparticipantresult.dto.EventClassParticipantResult;

import java.util.List;

public record EventClassResultResponse(Event event, EventClass eventClass, List<EventClassLeg> legs,
        List<EventClassParticipantResult> participantResults) {
}
