package org.joelson.orienteering.eventclass.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.joelson.orienteering.common.entity.AuditableEntity;
import org.joelson.orienteering.event.entity.EventEntity;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "event_class")
public class EventClassEntity extends AuditableEntity {

    @EmbeddedId
    private EventClassId eventClassId;

    @MapsId("eventId")
    @ManyToOne(optional = false)
    private EventEntity event;

    @Column(nullable = false)
    private String name;
}
