package com.vietnq.smoothie.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SaveRoleMenuFunctionRequest {
    private Long roleMenuFunctionId;
    private Long roleId;
    private Long functionId;
}