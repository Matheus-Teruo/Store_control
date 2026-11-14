package com.storecontrol.backend.repositories.events;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.storecontrol.backend.models.events.Event;

public interface EventRepository extends JpaRepository<Event, UUID> {
  @Query("SELECT e FROM Event e WHERE e.valid = true AND e.uuid = :uuid")
  Optional<Event> findByUuidValidTrue(UUID uuid);

  @Query("SELECT e FROM Event e WHERE e.valid = true AND e.slug = :slug")
  Optional<Event> findBySlugValidTrue(String slug);

  @Query("SELECT e FROM Event e WHERE e.valid = true")
  Page<Event> findAllValidTruePage(Pageable pageable);

  @Query("SELECT e FROM Event e WHERE e.valid = true ORDER BY e.eventName ASC")
  List<Event> findAllValidTrue();

  boolean existsByEventName(String eventName);

  boolean existsBySlug(String slug);
}
