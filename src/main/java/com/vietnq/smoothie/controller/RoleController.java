package com.vietnq.smoothie.controller;

import com.vietnq.smoothie.constant.smoothie.SmoothieConstant;
import com.vietnq.smoothie.dto.reponse.MenuResponse;
import com.vietnq.smoothie.dto.reponse.Response;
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
        try {
            RoleResponse roleResponse = roleService.saveRole(request);
            return success("saveRole", roleResponse);
        } catch (SmoothieException e) {
            logger.error("Save role failed: {}", e.getMessage());
            return error(e.getErrorCode());
        } catch (Exception e) {
            logger.error("Save role failed: {}", e.getMessage(), e);
            return error(SmoothieConstant.ErrorCode.E0001);
        }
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

    @PostMapping("/url/save")
    public Response saveRoleUrl(@RequestBody SaveRoleUrlRequest request) {
        try {
            RoleUrlResponse roleUrlResponse = roleService.saveRoleUrl(request);
            return success("saveRoleUrl", roleUrlResponse);
        } catch (SmoothieException e) {
            logger.error("Save role url failed: {}", e.getMessage());
            return error(e.getErrorCode());
        } catch (Exception e) {
            logger.error("Save role url failed: {}", e.getMessage(), e);
            return error(SmoothieConstant.ErrorCode.E0001);
        }
    }

    @PostMapping("/url/delete")
    public Response deleteRoleUrl(@RequestParam Long roleUrlId) {
        try {
            roleService.deleteRoleUrl(roleUrlId);
            return success("deleteRoleUrl", null);
        } catch (SmoothieException e) {
            logger.error("Delete role url failed: {}", e.getMessage());
            return error(e.getErrorCode());
        } catch (Exception e) {
            logger.error("Delete role url failed: {}", e.getMessage(), e);
            return error(SmoothieConstant.ErrorCode.E0001);
        }
    }

    @PostMapping("/url/disable")
    public Response disableRoleUrl(@RequestBody DisableRoleUrlRequest request) {
        try {
            RoleUrlResponse roleUrlResponse = roleService.disableRoleUrl(request);
            return success("disableRoleUrl", roleUrlResponse);
        } catch (SmoothieException e) {
            logger.error("Disable role url failed: {}", e.getMessage());
            return error(e.getErrorCode());
        } catch (Exception e) {
            logger.error("Disable role url failed: {}", e.getMessage(), e);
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
}