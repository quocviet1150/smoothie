package com.vietnq.smoothie.controller;

import com.vietnq.smoothie.constant.smoothie.SmoothieConstant;
import com.vietnq.smoothie.dto.reponse.Response;
import com.vietnq.smoothie.dto.reponse.RoleResponse;
import com.vietnq.smoothie.dto.reponse.RoleUrlResponse;
import com.vietnq.smoothie.dto.reponse.UserRoleResponse;
import com.vietnq.smoothie.dto.request.DisableRoleRequest;
import com.vietnq.smoothie.dto.request.DisableRoleUrlRequest;
import com.vietnq.smoothie.dto.request.SaveRoleRequest;
import com.vietnq.smoothie.dto.request.SaveRoleUrlRequest;
import com.vietnq.smoothie.dto.request.SaveUserRoleRequest;
import com.vietnq.smoothie.exception.SmoothieException;
import com.vietnq.smoothie.service.RoleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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
}