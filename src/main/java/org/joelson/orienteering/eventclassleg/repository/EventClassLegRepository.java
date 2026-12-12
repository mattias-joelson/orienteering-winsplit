package org.joelson.orienteering.eventclassleg.repository;

import org.joelson.orienteering.eventclassleg.entity.EventClassLegEntity;
import org.joelson.orienteering.eventclassleg.entity.EventClassLegId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventClassLegRepository extends JpaRepository<EventClassLegEntity, EventClassLegId> {

    List<EventClassLegEntity> findByIdEventIdAndIdClassIdOrderByIdLegOrderAsc(Integer eventId, Integer classId);
}
