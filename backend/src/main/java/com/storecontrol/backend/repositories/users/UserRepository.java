package com.storecontrol.backend.repositories.users;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.storecontrol.backend.models.users.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    @Query("SELECT u FROM User u WHERE u.valid = true AND u.uuid = :uuid")
    Optional<User> findByUuidValidTrue(UUID uuid);

    @Query("SELECT u FROM User u WHERE u.valid = true")
    List<User> findAllValidTrue();
}
