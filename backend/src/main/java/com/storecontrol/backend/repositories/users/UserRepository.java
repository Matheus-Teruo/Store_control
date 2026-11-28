package com.storecontrol.backend.repositories.users;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.security.core.userdetails.UserDetails;

import com.storecontrol.backend.models.users.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    @Query("SELECT u FROM User u WHERE u.valid = true AND u.id = :id")
    Optional<User> findByIdValidTrue(UUID id);

    @Query("SELECT u FROM User u WHERE u.valid = true")
    List<User> findAllValidTrue();

    boolean existsByUsername(String username);

    boolean existsByFullname(String fullname);

    boolean existsByIdAndFullname(UUID id, String fullname);

    UserDetails findByUsername(String username);
}
