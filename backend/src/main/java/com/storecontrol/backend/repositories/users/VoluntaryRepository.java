package com.storecontrol.backend.repositories.users;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.storecontrol.backend.models.users.Voluntary;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface VoluntaryRepository extends JpaRepository<Voluntary, UUID> {
  @Query("SELECT v FROM Voluntary v WHERE v.valid = true AND v.uuid = :uuid")
  Optional<Voluntary> findByUuidValidTrue(UUID uuid);

  @Query("SELECT v FROM Voluntary v WHERE v.valid = true AND v.user.id = :userUuid AND v.eventUuid = :eventUuid")
  Optional<Voluntary> findByEventUuidValidTrue(UUID userUuid, UUID eventUuid);

  @Query("SELECT v FROM Voluntary v WHERE v.valid = true AND v.user.id = :userUuid AND v.eventUuid = :eventUuid")
  Optional<Voluntary> findByUserIdAndEventIdValidTrue(UUID userUuid, UUID eventUuid);

  @Query("SELECT v FROM Voluntary v WHERE v.valid = true")
  Page<Voluntary> findAllValidTrue(Pageable pageable);

  @Query("SELECT v FROM Voluntary v WHERE v.valid = true")
  List<Voluntary> findAllValidTrue();
}
