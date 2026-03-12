package com.vietnq.smoothie.service;

import com.vietnq.smoothie.dto.reponse.*;
import com.vietnq.smoothie.dto.request.*;
import com.vietnq.smoothie.exception.SmoothieException;

import java.util.List;

public interface RoleService {

    RoleResponse saveRole(SaveRoleRequest request) throws SmoothieException;

    void deleteRole(Long roleId) throws SmoothieException;

    RoleResponse disableRole(DisableRoleRequest request) throws SmoothieException;

    UserRoleResponse saveUserRole(SaveUserRoleRequest request) throws SmoothieException;

    MenuResponse saveMenu(SaveMenuRequest request) throws SmoothieException;

    void deleteMenu(Long menuId) throws SmoothieException;

    MenuResponse disableMenu(DisableMenuRequest request) throws SmoothieException;

    RoleMenuResponse saveRoleMenu(SaveRoleMenuRequest request) throws SmoothieException;

    void deleteRoleMenu(Long roleMenuId) throws SmoothieException;

    List<MenuResponse> getMenusByUser(Long userId) throws SmoothieException;

    MenuFunctionResponse saveMenuFunction(SaveMenuFunctionRequest request) throws SmoothieException;

    void deleteMenuFunction(Long functionId) throws SmoothieException;

    MenuFunctionResponse disableMenuFunction(DisableMenuFunctionRequest request) throws SmoothieException;

    RoleMenuFunctionResponse saveRoleMenuFunction(SaveRoleMenuFunctionRequest request) throws SmoothieException;

    void deleteRoleMenuFunction(Long roleMenuFunctionId) throws SmoothieException;

    void checkPermissionMenuFunctionByMenuCode(Long userId, String menuCode, String functionCode) throws SmoothieException;
}