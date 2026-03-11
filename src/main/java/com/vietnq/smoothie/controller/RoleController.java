package com.vietnq.smoothie.controller;

import com.vietnq.smoothie.constant.smoothie.SmoothieConstant;
import com.vietnq.smoothie.dto.reponse.*;
import com.vietnq.smoothie.dto.request.*;
import com.vietnq.smoothie.exception.SmoothieException;
import com.vietnq.smoothie.service.RoleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/role")
public class RoleController extends BaseRestController {

    private static final Logger logger = LoggerFactory.getLogger(RoleController.class);

    @Autowired
    private RoleService roleService;

    @PostMapping("/save")
    public Response saveRole(@RequestBody SaveRoleRequest request) {
        return getRestResponse(
                SmoothieConstant.RoleManagement.ROLE_MANAGEMENT,
                SmoothieConstant.RoleManagement.MODE_CU,
                () -> success(SmoothieConstant.RoleManagement.SAVE_ROLE, roleService.saveRole(request))
        );
    }

    @PostMapping("/delete")
    public Response deleteRole(@RequestParam Long roleId) {
        try {
            roleService.deleteRole(roleId);
            return success("deleteRole", null);
        } catch (SmoothieException e) {
            logger.error("Delete role failed: {}", e.getMessage());
            return error(e.getErrorCode());
        } catch (Exception e) {
            logger.error("Delete role failed: {}", e.getMessage(), e);
            return error(SmoothieConstant.ErrorCode.E0001);
        }
    }

    @PostMapping("/disable")
    public Response disableRole(@RequestBody DisableRoleRequest request) {
        try {
            RoleResponse roleResponse = roleService.disableRole(request);
            return success("disableRole", roleResponse);
        } catch (SmoothieException e) {
            logger.error("Disable role failed: {}", e.getMessage());
            return error(e.getErrorCode());
        } catch (Exception e) {
            logger.error("Disable role failed: {}", e.getMessage(), e);
            return error(SmoothieConstant.ErrorCode.E0001);
        }
    }

    @PostMapping("/user/save")
    public Response saveUserRole(@RequestBody SaveUserRoleRequest request) {
        try {
            UserRoleResponse userRoleResponse = roleService.saveUserRole(request);
            return success("saveUserRole", userRoleResponse);
        } catch (SmoothieException e) {
            logger.error("Save user role failed: {}", e.getMessage());
            return error(e.getErrorCode());
        } catch (Exception e) {
            logger.error("Save user role failed: {}", e.getMessage(), e);
            return error(SmoothieConstant.ErrorCode.E0001);
        }
    }

    @PostMapping("/menu/save")
    public Response saveMenu(@RequestBody SaveMenuRequest request) {
        try {
            MenuResponse menuResponse = roleService.saveMenu(request);
            return success("saveMenu", menuResponse);
        } catch (SmoothieException e) {
            logger.error("Save menu failed: {}", e.getMessage());
            return error(e.getErrorCode());
        } catch (Exception e) {
            logger.error("Save menu failed: {}", e.getMessage(), e);
            return error(SmoothieConstant.ErrorCode.E0001);
        }
    }

    @PostMapping("/menu/delete")
    public Response deleteMenu(@RequestParam Long menuId) {
        try {
            roleService.deleteMenu(menuId);
            return success("deleteMenu", null);
        } catch (SmoothieException e) {
            logger.error("Delete menu failed: {}", e.getMessage());
            return error(e.getErrorCode());
        } catch (Exception e) {
            logger.error("Delete menu failed: {}", e.getMessage(), e);
            return error(SmoothieConstant.ErrorCode.E0001);
        }
    }

    @PostMapping("/menu/disable")
    public Response disableMenu(@RequestBody DisableMenuRequest request) {
        try {
            MenuResponse menuResponse = roleService.disableMenu(request);
            return success("disableMenu", menuResponse);
        } catch (SmoothieException e) {
            logger.error("Disable menu failed: {}", e.getMessage());
            return error(e.getErrorCode());
        } catch (Exception e) {
            logger.error("Disable menu failed: {}", e.getMessage(), e);
            return error(SmoothieConstant.ErrorCode.E0001);
        }
    }

    @PostMapping("/menu-role/save")
    public Response saveRoleMenu(@RequestBody SaveRoleMenuRequest request) {
        try {
            RoleMenuResponse roleMenuResponse = roleService.saveRoleMenu(request);
            return success("saveRoleMenu", roleMenuResponse);
        } catch (SmoothieException e) {
            logger.error("Save role menu failed: {}", e.getMessage());
            return error(e.getErrorCode());
        } catch (Exception e) {
            logger.error("Save role menu failed: {}", e.getMessage(), e);
            return error(SmoothieConstant.ErrorCode.E0001);
        }
    }

    @PostMapping("/menu-role/delete")
    public Response deleteRoleMenu(@RequestParam Long roleMenuId) {
        try {
            roleService.deleteRoleMenu(roleMenuId);
            return success("deleteRoleMenu", null);
        } catch (SmoothieException e) {
            logger.error("Delete role menu failed: {}", e.getMessage());
            return error(e.getErrorCode());
        } catch (Exception e) {
            logger.error("Delete role menu failed: {}", e.getMessage(), e);
            return error(SmoothieConstant.ErrorCode.E0001);
        }
    }

    @PostMapping("/menu/user")
    public Response getMenusByUser(@RequestParam Long userId) {
        try {
            List<MenuResponse> menuResponses = roleService.getMenusByUser(userId);
            return success("getMenusByUser", menuResponses);
        } catch (SmoothieException e) {
            logger.error("Get menus by user failed: {}", e.getMessage());
            return error(e.getErrorCode());
        } catch (Exception e) {
            logger.error("Get menus by user failed: {}", e.getMessage(), e);
            return error(SmoothieConstant.ErrorCode.E0001);
        }
    }

    @PostMapping("/menu-function/save")
    public Response saveMenuFunction(@RequestBody SaveMenuFunctionRequest request) {
        try {
            MenuFunctionResponse response = roleService.saveMenuFunction(request);
            return success("saveMenuFunction", response);
        } catch (SmoothieException e) {
            logger.error("Save menu function failed: {}", e.getMessage());
            return error(e.getErrorCode());
        } catch (Exception e) {
            logger.error("Save menu function failed: {}", e.getMessage(), e);
            return error(SmoothieConstant.ErrorCode.E0001);
        }
    }

    @PostMapping("/menu-function/delete")
    public Response deleteMenuFunction(@RequestParam Long functionId) {
        try {
            roleService.deleteMenuFunction(functionId);
            return success("deleteMenuFunction", null);
        } catch (SmoothieException e) {
            logger.error("Delete menu function failed: {}", e.getMessage());
            return error(e.getErrorCode());
        } catch (Exception e) {
            logger.error("Delete menu function failed: {}", e.getMessage(), e);
            return error(SmoothieConstant.ErrorCode.E0001);
        }
    }

    @PostMapping("/menu-function/disable")
    public Response disableMenuFunction(@RequestBody DisableMenuFunctionRequest request) {
        try {
            MenuFunctionResponse response = roleService.disableMenuFunction(request);
            return success("disableMenuFunction", response);
        } catch (SmoothieException e) {
            logger.error("Disable menu function failed: {}", e.getMessage());
            return error(e.getErrorCode());
        } catch (Exception e) {
            logger.error("Disable menu function failed: {}", e.getMessage(), e);
            return error(SmoothieConstant.ErrorCode.E0001);
        }
    }

    @PostMapping("/role-menu-function/save")
    public Response saveRoleMenuFunction(@RequestBody SaveRoleMenuFunctionRequest request) {
        try {
            RoleMenuFunctionResponse response = roleService.saveRoleMenuFunction(request);
            return success("saveRoleMenuFunction", response);
        } catch (SmoothieException e) {
            logger.error("Save role menu function failed: {}", e.getMessage());
            return error(e.getErrorCode());
        } catch (Exception e) {
            logger.error("Save role menu function failed: {}", e.getMessage(), e);
            return error(SmoothieConstant.ErrorCode.E0001);
        }
    }

    @PostMapping("/role-menu-function/delete")
    public Response deleteRoleMenuFunction(@RequestParam Long roleMenuFunctionId) {
        try {
            roleService.deleteRoleMenuFunction(roleMenuFunctionId);
            return success("deleteRoleMenuFunction", null);
        } catch (SmoothieException e) {
            logger.error("Delete role menu function failed: {}", e.getMessage());
            return error(e.getErrorCode());
        } catch (Exception e) {
            logger.error("Delete role menu function failed: {}", e.getMessage(), e);
            return error(SmoothieConstant.ErrorCode.E0001);
        }
    }
}