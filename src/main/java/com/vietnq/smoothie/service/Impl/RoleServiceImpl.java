package com.vietnq.smoothie.service.Impl;

import com.vietnq.smoothie.constant.smoothie.SmoothieConstant;
import com.vietnq.smoothie.constant.util.SmoothieUtil;
import com.vietnq.smoothie.dto.reponse.*;
import com.vietnq.smoothie.dto.request.*;
import com.vietnq.smoothie.entity.*;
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
    private MenuRepository menuRepository;

    @Autowired
    private RoleMenusRepository roleMenusRepository;

    @Autowired
    private MenuFunctionsRepository menuFunctionsRepository;

    @Autowired
    private RoleMenuFunctionsRepository roleMenuFunctionsRepository;

    @Override
    public RoleResponse saveRole(SaveRoleRequest request) throws SmoothieException {
        if (request == null || SmoothieUtil.isBlank(request.getRoleName())) {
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
        if (usersRepository.existsByRoles_RoleId(roleId)) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0023);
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
            if (usersRepository.existsByRoles_RoleId(role.getRoleId())) {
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
    public MenuResponse saveMenu(SaveMenuRequest request) throws SmoothieException {
        if (request == null || SmoothieUtil.isBlank(request.getMenuName()) || SmoothieUtil.isBlank(request.getPath())) {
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
        menu.setMenuCode(request.getMenuCode());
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

        List<MenuFunctions> functions = menuFunctionsRepository.findByMenu_MenuId(menuId);
        if (functions != null && !functions.isEmpty()) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0035);
        }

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

        Long roleId = roleMenu.getRole().getRoleId();
        Long menuId = roleMenu.getMenu().getMenuId();

        boolean used = roleMenuFunctionsRepository
                .existsByRole_RoleIdAndFunction_Menu_MenuId(roleId, menuId);

        if (used) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0034);
        }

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

    @Override
    public RoleMenuFunctionResponse saveRoleMenuFunction(SaveRoleMenuFunctionRequest request) throws SmoothieException {
        if (request == null || request.getRoleId() == null || request.getFunctionId() == null) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
        }

        Roles role = rolesRepository.findById(request.getRoleId())
                .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0012));

        MenuFunctions function = menuFunctionsRepository.findById(request.getFunctionId())
                .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0024));

        Long menuId = function.getMenu().getMenuId();

        boolean hasRoleMenu = roleMenusRepository.existsByRole_RoleIdAndMenu_MenuId(role.getRoleId(), menuId);
        if (!hasRoleMenu) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0025);
        }

        RoleMenuFunctions roleMenuFunction;
        boolean isCreate = request.getRoleMenuFunctionId() == null;

        if (isCreate) {
            boolean exists = roleMenuFunctionsRepository.existsByRole_RoleIdAndFunction_FunctionId(
                    role.getRoleId(),
                    function.getFunctionId()
            );
            if (exists) {
                throw new SmoothieException(SmoothieConstant.ErrorCode.E0026);
            }

            roleMenuFunction = new RoleMenuFunctions();
        } else {
            roleMenuFunction = roleMenuFunctionsRepository.findById(request.getRoleMenuFunctionId())
                    .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0027));

            Optional<RoleMenuFunctions> existing = roleMenuFunctionsRepository
                    .findByRole_RoleIdAndFunction_FunctionId(role.getRoleId(), function.getFunctionId());

            if (existing.isPresent() &&
                    !existing.get().getRoleMenuFunctionId().equals(roleMenuFunction.getRoleMenuFunctionId())) {
                throw new SmoothieException(SmoothieConstant.ErrorCode.E0026);
            }
        }

        roleMenuFunction.setRole(role);
        roleMenuFunction.setFunction(function);

        RoleMenuFunctions saved = roleMenuFunctionsRepository.save(roleMenuFunction);

        RoleMenuFunctionResponse response = new RoleMenuFunctionResponse();
        response.setRoleMenuFunctionId(saved.getRoleMenuFunctionId());
        response.setRoleId(saved.getRole().getRoleId());
        response.setRoleName(saved.getRole().getRoleName());
        response.setMenuId(saved.getFunction().getMenu().getMenuId());
        response.setMenuName(saved.getFunction().getMenu().getMenuName());
        response.setFunctionId(saved.getFunction().getFunctionId());
        response.setFunctionCode(saved.getFunction().getFunctionCode());
        response.setFunctionName(saved.getFunction().getFunctionName());

        return response;
    }

    @Override
    public MenuFunctionResponse saveMenuFunction(SaveMenuFunctionRequest request) throws SmoothieException {
        if (request == null
                || request.getMenuId() == null
                || SmoothieUtil.isBlank(request.getFunctionCode())
                || SmoothieUtil.isBlank(request.getFunctionName())) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
        }

        Menus menu = menuRepository.findById(request.getMenuId())
                .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0021));

        String functionCode = request.getFunctionCode().trim().toUpperCase();

        MenuFunctions function;
        boolean isCreate = request.getFunctionId() == null;

        if (isCreate) {
            boolean exists = menuFunctionsRepository.existsByMenu_MenuIdAndFunctionCode(menu.getMenuId(), functionCode);
            if (exists) {
                throw new SmoothieException(SmoothieConstant.ErrorCode.E0028);
            }

            function = new MenuFunctions();
            function.setMenu(menu);
            function.setActive(true);
        } else {
            function = menuFunctionsRepository.findById(request.getFunctionId())
                    .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0024));

            Optional<MenuFunctions> existing = menuFunctionsRepository.findByMenu_MenuIdAndFunctionCode(menu.getMenuId(), functionCode);
            if (existing.isPresent() && !existing.get().getFunctionId().equals(function.getFunctionId())) {
                throw new SmoothieException(SmoothieConstant.ErrorCode.E0028);
            }

            function.setMenu(menu);
        }

        function.setFunctionCode(functionCode);
        function.setFunctionName(request.getFunctionName().trim());

        MenuFunctions saved = menuFunctionsRepository.save(function);

        MenuFunctionResponse response = new MenuFunctionResponse();
        response.setFunctionId(saved.getFunctionId());
        response.setMenuId(saved.getMenu().getMenuId());
        response.setMenuName(saved.getMenu().getMenuName());
        response.setFunctionCode(saved.getFunctionCode());
        response.setFunctionName(saved.getFunctionName());
        response.setActive(saved.isActive());

        return response;
    }

    @Override
    public void deleteMenuFunction(Long functionId) throws SmoothieException {
        if (functionId == null) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
        }

        MenuFunctions function = menuFunctionsRepository.findById(functionId)
                .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0031));

        List<RoleMenuFunctions> roleMenuFunctions = roleMenuFunctionsRepository.findByFunction_FunctionId(functionId);
        if (roleMenuFunctions != null && !roleMenuFunctions.isEmpty()) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0032);
        }

        menuFunctionsRepository.delete(function);
    }

    @Override
    public MenuFunctionResponse disableMenuFunction(DisableMenuFunctionRequest request) throws SmoothieException {
        if (request == null || request.getFunctionId() == null || request.getActive() == null) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
        }

        MenuFunctions function = menuFunctionsRepository.findById(request.getFunctionId())
                .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0031));

        if (!request.getActive()) {
            List<RoleMenuFunctions> roleMenuFunctions = roleMenuFunctionsRepository.findByFunction_FunctionId(function.getFunctionId());
            if (roleMenuFunctions != null && !roleMenuFunctions.isEmpty()) {
                throw new SmoothieException(SmoothieConstant.ErrorCode.E0032);
            }
        }

        function.setActive(request.getActive());
        MenuFunctions saved = menuFunctionsRepository.save(function);

        MenuFunctionResponse response = new MenuFunctionResponse();
        response.setFunctionId(saved.getFunctionId());
        response.setMenuId(saved.getMenu().getMenuId());
        response.setMenuName(saved.getMenu().getMenuName());
        response.setFunctionCode(saved.getFunctionCode());
        response.setFunctionName(saved.getFunctionName());
        response.setActive(saved.isActive());

        return response;
    }

    @Override
    public void deleteRoleMenuFunction(Long roleMenuFunctionId) throws SmoothieException {
        if (roleMenuFunctionId == null) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
        }

        RoleMenuFunctions roleMenuFunction = roleMenuFunctionsRepository.findById(roleMenuFunctionId)
                .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0033));

        roleMenuFunctionsRepository.delete(roleMenuFunction);
    }

    @Override
    public void checkPermissionMenuFunctionByMenuCode(Long userId, String menuCode, String functionCode) throws SmoothieException {
        if (userId == null || SmoothieUtil.isBlank(menuCode)) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
        }
        Menus menu = menuRepository.findByMenuCode(menuCode.trim())
                .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0067));
        checkPermissionMenuFunction(userId, menu.getMenuId(), functionCode);
    }

    private void checkPermissionMenuFunction(Long userId, Long menuId, String functionCode) throws SmoothieException {
        if (userId == null || menuId == null) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0015);
        }
        Users user = usersRepository.findById(userId)
                .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0012));
        if (user.getRoles() == null || user.getRoles().isEmpty()) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0067);
        }
        Menus menu = menuRepository.findById(menuId)
                .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0067));
        if (!menu.isActive() || !menu.isVisible()) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0067);
        }
        Set<Long> activeRoleIds = user.getRoles().stream()
                .filter(role -> role != null && role.isActive())
                .map(Roles::getRoleId)
                .collect(Collectors.toSet());
        if (activeRoleIds.isEmpty()) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0067);
        }
        boolean hasMenuPermission =
                roleMenusRepository.existsByRole_RoleIdInAndMenu_MenuId(activeRoleIds, menuId);
        if (!hasMenuPermission) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0067);
        }
        if (SmoothieUtil.isBlank(functionCode)) {
            return;
        }
        MenuFunctions function = menuFunctionsRepository
                .findByMenu_MenuIdAndFunctionCode(menuId, functionCode.trim().toUpperCase())
                .orElseThrow(() -> new SmoothieException(SmoothieConstant.ErrorCode.E0067));
        if (!function.isActive()) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0067);
        }
        boolean hasFunctionPermission =
                roleMenuFunctionsRepository.existsByRole_RoleIdInAndFunction_FunctionId(
                        activeRoleIds, function.getFunctionId()
                );
        if (!hasFunctionPermission) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0067);
        }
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
}