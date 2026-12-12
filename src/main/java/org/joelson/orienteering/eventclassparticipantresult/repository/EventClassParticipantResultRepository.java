package org.joelson.orienteering.eventclassparticipantresult.repository;

import org.joelson.orienteering.eventclassparticipantlegresult.entity.EventClassParticipantLegResultEntity;
import org.joelson.orienteering.eventclassparticipantresult.entity.EventClassParticipantResultEntity;
import org.joelson.orienteering.eventclassparticipantresult.entity.EventClassParticipantResultId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventClassParticipantResultRepository
        extends JpaRepository<EventClassParticipantResultEntity, EventClassParticipantResultId> {

    List<EventClassParticipantResultEntity> findByIdEventIdAndIdClassId(
            Integer eventId,
            Integer classId
    );
}
