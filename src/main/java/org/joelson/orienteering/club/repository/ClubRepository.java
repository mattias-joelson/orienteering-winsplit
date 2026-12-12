package org.joelson.orienteering.club.repository;

import org.joelson.orienteering.club.entity.ClubEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClubRepository extends JpaRepository<ClubEntity, Integer> {

    Optional<ClubEntity> findByName(String name);
}
