package com.vietnq.smoothie.service;

import com.vietnq.smoothie.dto.reponse.MenuResponse;
import com.vietnq.smoothie.dto.reponse.RoleMenuResponse;
import com.vietnq.smoothie.dto.reponse.RoleResponse;
import com.vietnq.smoothie.dto.reponse.RoleUrlResponse;
import com.vietnq.smoothie.dto.reponse.UserRoleResponse;
import com.vietnq.smoothie.dto.request.DisableMenuRequest;
import com.vietnq.smoothie.dto.request.DisableRoleRequest;
import com.vietnq.smoothie.dto.request.DisableRoleUrlRequest;
import com.vietnq.smoothie.dto.request.SaveMenuRequest;
import com.vietnq.smoothie.dto.request.SaveRoleMenuRequest;
import com.vietnq.smoothie.dto.request.SaveRoleRequest;
import com.vietnq.smoothie.dto.request.SaveRoleUrlRequest;
import com.vietnq.smoothie.dto.request.SaveUserRoleRequest;
import com.vietnq.smoothie.exception.SmoothieException;

import java.util.List;

public interface RoleService {

    RoleResponse saveRole(SaveRoleRequest request) throws SmoothieException;

    void deleteRole(Long roleId) throws SmoothieException;

    RoleResponse disableRole(DisableRoleRequest request) throws SmoothieException;

    UserRoleResponse saveUserRole(SaveUserRoleRequest request) throws SmoothieException;

    RoleUrlResponse saveRoleUrl(SaveRoleUrlRequest request) throws SmoothieException;

    void deleteRoleUrl(Long roleUrlId) throws SmoothieException;

    RoleUrlResponse disableRoleUrl(DisableRoleUrlRequest request) throws SmoothieException;

    MenuResponse saveMenu(SaveMenuRequest request) throws SmoothieException;

    void deleteMenu(Long menuId) throws SmoothieException;

    MenuResponse disableMenu(DisableMenuRequest request) throws SmoothieException;

    RoleMenuResponse saveRoleMenu(SaveRoleMenuRequest request) throws SmoothieException;

    void deleteRoleMenu(Long roleMenuId) throws SmoothieException;

    List<MenuResponse> getMenusByUser(Long userId) throws SmoothieException;
}