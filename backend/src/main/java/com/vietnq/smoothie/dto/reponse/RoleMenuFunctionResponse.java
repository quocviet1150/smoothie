package com.vietnq.smoothie.dto.reponse;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoleMenuFunctionResponse {
    private Long roleMenuFunctionId;
    private Long roleId;
    private String roleName;
    private Long menuId;
    private String menuName;
    private Long functionId;
    private String functionCode;
    private String functionName;
}