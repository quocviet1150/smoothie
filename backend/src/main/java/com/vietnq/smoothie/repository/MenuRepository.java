package com.vietnq.smoothie.repository;

import com.vietnq.smoothie.entity.Menus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MenuRepository extends JpaRepository<Menus, Long> {
    Optional<Menus> findByMenuCode(String menuCode);
}