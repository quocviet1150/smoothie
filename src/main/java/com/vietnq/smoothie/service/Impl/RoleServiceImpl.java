package com.vietnq.smoothie.service.Impl;

import com.vietnq.smoothie.constant.smoothie.SmoothieConstant;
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
import com.vietnq.smoothie.entity.Menus;
import com.vietnq.smoothie.entity.RoleMenus;
import com.vietnq.smoothie.entity.RoleUrls;
import com.vietnq.smoothie.entity.Roles;
import com.vietnq.smoothie.entity.Users;
import com.vietnq.smoothie.exception.SmoothieException;
import com.vietnq.smoothie.repository.*;
import com.vietnq.smoothie.service.RoleService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RolesRepository rolesRepository;

    @Autowired
    private UserRepository usersRepository;

    @Autowired
    private RoleUrlsRepository roleUrlsRepository;

    @Autowired
    private MenuRepository menuRepository;

    @Autowired
    private RoleMenusRepository roleMenusRepository;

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

        List<RoleMenus> roleMenus = roleMenusRepository.findByRole_RoleId(roleId);
        if (roleMenus != null && !roleMenus.isEmpty()) {
            roleMenusRepository.deleteAll(roleMenus);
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

        if (!request.getActive()) {
            List<Users> users = usersRepository.findAll();
            for (Users user : users) {
                if (user.getRoles() != null && user.getRoles().stream().anyMatch(r -> r.getRoleId().equals(role.getRoleId()))) {
                    throw new SmoothieException(SmoothieConstant.ErrorCode.E0023);
                }
            }
            List<RoleUrls> roleUrls = roleUrlsRepository.findByRole_RoleId(role.getRoleId());
            if (roleUrls != null && !roleUrls.isEmpty()) {
                throw new SmoothieException(SmoothieConstant.ErrorCode.E0023);
            }
            List<RoleMenus> roleMenus = roleMenusRepository.findByRole_RoleId(role.getRoleId());
            if (roleMenus != null && !roleMenus.isEmpty()) {
                throw new SmoothieException(SmoothieConstant.ErrorCode.E0023);
            }
        }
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
        if (request == null || isBlank(request.getUrlPattern()) || isBlank(request.getHttpMethod())) {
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
                    roleUrl.getRole().getRoleId(), urlPattern, httpMethod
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

    @Override
    public MenuResponse saveMenu(SaveMenuRequest request) throws SmoothieException {
        if (request == null || isBlank(request.getMenuName()) || isBlank(request.getPath())) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
        }

        Menus menu;
        boolean isCreate = request.getMenuId() == null;

        if (isCreate) {
            menu = new Menus();
            menu.setActive(true);
            menu.setVisible(true);
        } else {
            menu = menuRepository.findById(request.getMenuId())
                    .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0029));
        }

        menu.setMenuName(request.getMenuName().trim());
        menu.setPath(request.getPath().trim());
        menu.setIcon(request.getIcon());
        menu.setSortOrder(request.getSortOrder());

        if (request.getVisible() != null) {
            menu.setVisible(request.getVisible());
        }

        if (request.getParentMenuId() != null) {
            Menus parentMenu = menuRepository.findById(request.getParentMenuId())
                    .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0029));
            menu.setParentMenu(parentMenu);
        } else {
            menu.setParentMenu(null);
        }

        Menus savedMenu = menuRepository.save(menu);

        return mapMenu(savedMenu);
    }

    @Override
    public void deleteMenu(Long menuId) throws SmoothieException {
        if (menuId == null) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
        }

        Menus menu = menuRepository.findById(menuId)
                .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0029));

        List<RoleMenus> roleMenus = roleMenusRepository.findByMenu_MenuId(menuId);
        if (roleMenus != null && !roleMenus.isEmpty()) {
            roleMenusRepository.deleteAll(roleMenus);
        }

        menuRepository.delete(menu);
    }

    @Override
    public MenuResponse disableMenu(DisableMenuRequest request) throws SmoothieException {
        if (request == null || request.getMenuId() == null || request.getActive() == null) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
        }

        Menus menu = menuRepository.findById(request.getMenuId())
                .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0029));

        menu.setActive(request.getActive());
        Menus savedMenu = menuRepository.save(menu);

        return mapMenu(savedMenu);
    }

    @Override
    public RoleMenuResponse saveRoleMenu(SaveRoleMenuRequest request) throws SmoothieException {
        if (request == null || request.getRoleId() == null || request.getMenuId() == null) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
        }

        RoleMenus roleMenu;
        boolean isCreate = request.getRoleMenuId() == null;

        Roles role = rolesRepository.findById(request.getRoleId())
                .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0012));

        Menus menu = menuRepository.findById(request.getMenuId())
                .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0029));

        if (isCreate) {
            boolean exists = roleMenusRepository.existsByRole_RoleIdAndMenu_MenuId(role.getRoleId(), menu.getMenuId());
            if (exists) {
                throw new SmoothieException(SmoothieConstant.ErrorCode.E0027);
            }
            roleMenu = new RoleMenus();
        } else {
            roleMenu = roleMenusRepository.findById(request.getRoleMenuId())
                    .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0028));

            Optional<RoleMenus> existingRoleMenu = roleMenusRepository.findByRole_RoleIdAndMenu_MenuId(
                    role.getRoleId(), menu.getMenuId()
            );

            if (existingRoleMenu.isPresent() &&
                    !existingRoleMenu.get().getRoleMenuId().equals(roleMenu.getRoleMenuId())) {
                throw new SmoothieException(SmoothieConstant.ErrorCode.E0027);
            }
        }

        roleMenu.setRole(role);
        roleMenu.setMenu(menu);

        RoleMenus savedRoleMenu = roleMenusRepository.save(roleMenu);

        RoleMenuResponse response = new RoleMenuResponse();
        response.setRoleMenuId(savedRoleMenu.getRoleMenuId());
        response.setRoleId(savedRoleMenu.getRole().getRoleId());
        response.setRoleName(savedRoleMenu.getRole().getRoleName());
        response.setMenuId(savedRoleMenu.getMenu().getMenuId());
        response.setMenuName(savedRoleMenu.getMenu().getMenuName());
        response.setPath(savedRoleMenu.getMenu().getPath());
        return response;
    }

    @Override
    public void deleteRoleMenu(Long roleMenuId) throws SmoothieException {
        if (roleMenuId == null) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
        }

        RoleMenus roleMenu = roleMenusRepository.findById(roleMenuId)
                .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0028));

        roleMenusRepository.delete(roleMenu);
    }

    @Override
    public List<MenuResponse> getMenusByUser(Long userId) throws SmoothieException {
        if (userId == null) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
        }

        Users user = usersRepository.findById(userId)
                .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0012));

        if (user.getRoles() == null || user.getRoles().isEmpty()) {
            return List.of();
        }

        Set<Long> roleIds = user.getRoles().stream()
                .map(Roles::getRoleId)
                .collect(Collectors.toSet());

        List<RoleMenus> roleMenus = roleMenusRepository.findByRole_RoleIdIn(roleIds);

        return roleMenus.stream()
                .map(RoleMenus::getMenu)
                .filter(menu -> menu != null && menu.isActive() && menu.isVisible())
                .distinct()
                .sorted(Comparator.comparing(Menus::getSortOrder, Comparator.nullsLast(Integer::compareTo)))
                .map(this::mapMenu)
                .collect(Collectors.toList());
    }

    private MenuResponse mapMenu(Menus menu) {
        MenuResponse response = new MenuResponse();
        response.setMenuId(menu.getMenuId());
        response.setMenuName(menu.getMenuName());
        response.setPath(menu.getPath());
        response.setIcon(menu.getIcon());
        response.setSortOrder(menu.getSortOrder());
        response.setVisible(menu.isVisible());
        response.setActive(menu.isActive());
        response.setParentMenuId(menu.getParentMenu() != null ? menu.getParentMenu().getMenuId() : null);
        return response;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}