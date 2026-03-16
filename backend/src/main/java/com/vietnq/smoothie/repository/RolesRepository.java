package com.vietnq.smoothie.repository;

import com.vietnq.smoothie.entity.Roles;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RolesRepository extends JpaRepository<Roles, Long> {
    Optional<Roles> findByRoleName(String roleName);
    boolean existsByRoleName(String roleName);
}