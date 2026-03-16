package com.vietnq.smoothie.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SaveRoleRequest {
    private Long roleId;
    private String roleName;
    private String description;
}