package com.vietnq.smoothie.service.Impl;

import com.vietnq.smoothie.constant.smoothie.SmoothieConstant;
import com.vietnq.smoothie.dto.reponse.RoleResponse;
import com.vietnq.smoothie.dto.reponse.RoleUrlResponse;
import com.vietnq.smoothie.dto.reponse.UserRoleResponse;
import com.vietnq.smoothie.dto.request.DisableRoleRequest;
import com.vietnq.smoothie.dto.request.DisableRoleUrlRequest;
import com.vietnq.smoothie.dto.request.SaveRoleRequest;
import com.vietnq.smoothie.dto.request.SaveRoleUrlRequest;
import com.vietnq.smoothie.dto.request.SaveUserRoleRequest;
import com.vietnq.smoothie.entity.RoleUrls;
import com.vietnq.smoothie.entity.Roles;
import com.vietnq.smoothie.entity.Users;
import com.vietnq.smoothie.exception.SmoothieException;
import com.vietnq.smoothie.repository.RoleUrlsRepository;
import com.vietnq.smoothie.repository.RolesRepository;
import com.vietnq.smoothie.repository.UserRepository;
import com.vietnq.smoothie.service.RoleService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
@Transactional
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RolesRepository rolesRepository;

    @Autowired
    private UserRepository usersRepository;

    @Autowired
    private RoleUrlsRepository roleUrlsRepository;

    @Override
    public RoleResponse saveRole(SaveRoleRequest request) throws SmoothieException {
        if (request == null || isBlank(request.getRoleName())) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
        }

        String roleName = request.getRoleName().trim();
        Roles role;
        boolean isCreate = request.getRoleId() == null;

        if (isCreate) {
            if (rolesRepository.existsByRoleName(roleName)) {
                throw new SmoothieException(SmoothieConstant.ErrorCode.E0022);
            }
            role = new Roles();
            role.setActive(true);
        } else {
            role = rolesRepository.findById(request.getRoleId())
                    .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0012));

            Optional<Roles> existingRole = rolesRepository.findByRoleName(roleName);
            if (existingRole.isPresent() && !existingRole.get().getRoleId().equals(role.getRoleId())) {
                throw new SmoothieException(SmoothieConstant.ErrorCode.E0022);
            }
        }

        role.setRoleName(roleName);
        role.setDescription(request.getDescription());
        Roles savedRole = rolesRepository.save(role);
        RoleResponse response = new RoleResponse();
        response.setRoleId(savedRole.getRoleId());
        response.setRoleName(savedRole.getRoleName());
        response.setDescription(savedRole.getDescription());
        response.setActive(savedRole.isActive());

        return response;
    }

    @Override
    public void deleteRole(Long roleId) throws SmoothieException {
        if (roleId == null) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
        }

        Roles role = rolesRepository.findById(roleId)
                .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0012));

        List<Users> users = usersRepository.findAll();
        for (Users user : users) {
            if (user.getRoles() != null && user.getRoles().stream().anyMatch(r -> r.getRoleId().equals(roleId))) {
                throw new SmoothieException(SmoothieConstant.ErrorCode.E0023);
            }
        }

        List<RoleUrls> roleUrls = roleUrlsRepository.findByRole_RoleId(roleId);
        if (roleUrls != null && !roleUrls.isEmpty()) {
            roleUrlsRepository.deleteAll(roleUrls);
        }

        rolesRepository.delete(role);
    }

    @Override
    public RoleResponse disableRole(DisableRoleRequest request) throws SmoothieException {
        if (request == null || request.getRoleId() == null || request.getActive() == null) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
        }

        Roles role = rolesRepository.findById(request.getRoleId())
                .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0012));

        role.setActive(request.getActive());
        Roles savedRole = rolesRepository.save(role);

        RoleResponse response = new RoleResponse();
        response.setRoleId(savedRole.getRoleId());
        response.setRoleName(savedRole.getRoleName());
        response.setDescription(savedRole.getDescription());
        response.setActive(savedRole.isActive());

        return response;
    }

    @Override
    public UserRoleResponse saveUserRole(SaveUserRoleRequest request) throws SmoothieException {
        if (request == null || request.getUserId() == null || request.getRoleId() == null) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
        }

        Users user = usersRepository.findById(request.getUserId())
                .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0012));

        Roles role = rolesRepository.findById(request.getRoleId())
                .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0012));

        if (!role.isActive()) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0024);
        }

        user.setRoles(Set.of(role));
        Users savedUser = usersRepository.save(user);

        UserRoleResponse response = new UserRoleResponse();
        response.setUserId(savedUser.getUserId());
        response.setUsername(savedUser.getUsername());
        response.setRoleId(role.getRoleId());
        response.setRoleName(role.getRoleName());

        return response;
    }

    @Override
    public RoleUrlResponse saveRoleUrl(SaveRoleUrlRequest request) throws SmoothieException {
        if (request == null
                || isBlank(request.getUrlPattern())
                || isBlank(request.getHttpMethod())) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
        }

        String urlPattern = request.getUrlPattern().trim();
        String httpMethod = request.getHttpMethod().trim().toUpperCase();

        RoleUrls roleUrl;
        boolean isCreate = request.getRoleUrlId() == null;

        if (isCreate) {
            if (request.getRoleId() == null) {
                throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
            }

            Roles role = rolesRepository.findById(request.getRoleId())
                    .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0012));

            boolean exists = roleUrlsRepository.existsByRole_RoleIdAndUrlPatternAndHttpMethod(
                    role.getRoleId(), urlPattern, httpMethod
            );
            if (exists) {
                throw new SmoothieException(SmoothieConstant.ErrorCode.E0025);
            }

            roleUrl = new RoleUrls();
            roleUrl.setRole(role);
            roleUrl.setActive(true);
        } else {
            roleUrl = roleUrlsRepository.findById(request.getRoleUrlId())
                    .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0026));

            Optional<RoleUrls> existingRoleUrl = roleUrlsRepository.findByRole_RoleIdAndUrlPatternAndHttpMethod(
                    roleUrl.getRole().getRoleId(),
                    urlPattern,
                    httpMethod
            );

            if (existingRoleUrl.isPresent() &&
                    !existingRoleUrl.get().getRoleUrlId().equals(roleUrl.getRoleUrlId())) {
                throw new SmoothieException(SmoothieConstant.ErrorCode.E0025);
            }
        }

        roleUrl.setUrlPattern(urlPattern);
        roleUrl.setHttpMethod(httpMethod);

        RoleUrls savedRoleUrl = roleUrlsRepository.save(roleUrl);

        RoleUrlResponse response = new RoleUrlResponse();
        response.setRoleUrlId(savedRoleUrl.getRoleUrlId());
        response.setRoleId(savedRoleUrl.getRole().getRoleId());
        response.setRoleName(savedRoleUrl.getRole().getRoleName());
        response.setUrlPattern(savedRoleUrl.getUrlPattern());
        response.setHttpMethod(savedRoleUrl.getHttpMethod());
        response.setActive(savedRoleUrl.isActive());

        return response;
    }

    @Override
    public void deleteRoleUrl(Long roleUrlId) throws SmoothieException {
        if (roleUrlId == null) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
        }

        RoleUrls roleUrl = roleUrlsRepository.findById(roleUrlId)
                .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0026));

        roleUrlsRepository.delete(roleUrl);
    }

    @Override
    public RoleUrlResponse disableRoleUrl(DisableRoleUrlRequest request) throws SmoothieException {
        if (request == null || request.getRoleUrlId() == null || request.getActive() == null) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
        }
        RoleUrls roleUrl = roleUrlsRepository.findById(request.getRoleUrlId())
                .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0026));
        roleUrl.setActive(request.getActive());
        RoleUrls savedRoleUrl = roleUrlsRepository.save(roleUrl);
        RoleUrlResponse response = new RoleUrlResponse();
        response.setRoleUrlId(savedRoleUrl.getRoleUrlId());
        response.setRoleId(savedRoleUrl.getRole().getRoleId());
        response.setRoleName(savedRoleUrl.getRole().getRoleName());
        response.setUrlPattern(savedRoleUrl.getUrlPattern());
        response.setHttpMethod(savedRoleUrl.getHttpMethod());
        response.setActive(savedRoleUrl.isActive());

        return response;
    }
    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}