package com.storecontrol.backend.repositories.users;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.security.core.userdetails.UserDetails;

import com.storecontrol.backend.models.users.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    @Query("SELECT u FROM User u WHERE u.valid = true AND u.uuid = :uuid")
    Optional<User> findByUuidValidTrue(UUID uuid);

    @Query("SELECT u FROM User u WHERE u.valid = true")
    List<User> findAllValidTrue();

    boolean existsByUserUsername(String username);

    boolean existsByFullname(String fullname);

    boolean existsByUuidAndFullname(UUID uuid, String fullname);

    UserDetails findByUserUsername(String username);
}
