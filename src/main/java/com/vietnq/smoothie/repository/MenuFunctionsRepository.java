package com.vietnq.smoothie.repository;

import com.vietnq.smoothie.entity.MenuFunctions;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MenuFunctionsRepository extends JpaRepository<MenuFunctions, Long> {

    List<MenuFunctions> findByMenu_MenuId(Long menuId);

    Optional<MenuFunctions> findByMenu_MenuIdAndFunctionCode(Long menuId, String functionCode);

    boolean existsByMenu_MenuIdAndFunctionCode(Long menuId, String functionCode);
}