package com.vietnq.smoothie.repository;

import com.vietnq.smoothie.entity.RoleMenuFunctions;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface RoleMenuFunctionsRepository extends JpaRepository<RoleMenuFunctions, Long> {

    List<RoleMenuFunctions> findByRole_RoleId(Long roleId);

    List<RoleMenuFunctions> findByFunction_FunctionId(Long functionId);

    Optional<RoleMenuFunctions> findByRole_RoleIdAndFunction_FunctionId(Long roleId, Long functionId);

    boolean existsByRole_RoleIdAndFunction_FunctionId(Long roleId, Long functionId);

    boolean existsByRole_RoleIdAndFunction_Menu_MenuId(Long roleId, Long menuId);

    boolean existsByRole_RoleIdInAndFunction_FunctionId(Set<Long> roleIds, Long functionId);
}