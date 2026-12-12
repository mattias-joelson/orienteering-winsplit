package org.joelson.orienteering.eventclassparticipantlegresult.repository;

import org.joelson.orienteering.eventclassparticipantlegresult.entity.EventClassParticipantLegResultEntity;
import org.joelson.orienteering.eventclassparticipantlegresult.entity.EventClassParticipantLegResultId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventClassParticipantLegResultRepository
        extends JpaRepository<EventClassParticipantLegResultEntity, EventClassParticipantLegResultId> {

//    List<EventClassParticipantLegResultEntity> findByIdEventIdAndIdClassIdOrderByIdLegOrderAsc(
//            Integer eventId,
//            Integer classId
//    );
}
