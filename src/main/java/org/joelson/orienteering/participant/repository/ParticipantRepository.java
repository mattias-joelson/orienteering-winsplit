package org.joelson.orienteering.participant.repository;

import org.joelson.orienteering.participant.entity.ParticipantEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ParticipantRepository extends JpaRepository<ParticipantEntity, Integer> {

    Optional<ParticipantEntity> findByNameAndClub_Name(String name, String clubName);

    Optional<ParticipantEntity> findByNameAndClubIsNull(String name);
}
