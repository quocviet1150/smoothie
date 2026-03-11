package com.vietnq.smoothie.repository;

import com.vietnq.smoothie.entity.RoleMenus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface RoleMenusRepository extends JpaRepository<RoleMenus, Long> {

    List<RoleMenus> findByRole_RoleId(Long roleId);

    List<RoleMenus> findByMenu_MenuId(Long menuId);

    List<RoleMenus> findByRole_RoleIdIn(Set<Long> roleIds);

    Optional<RoleMenus> findByRole_RoleIdAndMenu_MenuId(Long roleId, Long menuId);

    boolean existsByRole_RoleIdAndMenu_MenuId(Long roleId, Long menuId);

    boolean existsByRole_RoleIdInAndMenu_MenuId(Set<Long> roleIds, Long menuId);
}