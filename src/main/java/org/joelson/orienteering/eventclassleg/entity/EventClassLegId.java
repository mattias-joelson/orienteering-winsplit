package org.joelson.orienteering.eventclassleg.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.joelson.orienteering.eventclass.entity.EventClassId;

import java.io.Serializable;

@Getter
@Setter
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class EventClassLegId implements Serializable {

    @Column(name = "event_id", updatable = false, nullable = false)
    private Integer eventId;

    @Column(name = "class_id", updatable = false, nullable = false)
    private Integer classId;

    @Column(name = "leg_order", updatable = false, nullable = false)
    private Integer legOrder;
}
