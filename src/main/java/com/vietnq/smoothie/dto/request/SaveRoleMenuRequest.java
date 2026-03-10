package com.vietnq.smoothie.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SaveRoleMenuRequest {
    private Long roleMenuId;
    private Long roleId;
    private Long menuId;
}