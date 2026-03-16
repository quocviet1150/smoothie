package com.vietnq.smoothie.dto.reponse;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoleMenuResponse {
    private Long roleMenuId;
    private Long roleId;
    private String roleName;
    private Long menuId;
    private String menuName;
    private String path;
}