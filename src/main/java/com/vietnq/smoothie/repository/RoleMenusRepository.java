package com.vietnq.smoothie.repository;

import com.vietnq.smoothie.entity.RoleMenus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoleMenusRepository extends JpaRepository<RoleMenus, Long> {

    List<RoleMenus> findByRole_RoleId(Long roleId);
}