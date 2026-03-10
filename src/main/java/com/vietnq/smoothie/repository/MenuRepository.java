package com.vietnq.smoothie.repository;

import com.vietnq.smoothie.entity.Menus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuRepository extends JpaRepository<Menus, Long> {
}