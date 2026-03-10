package com.vietnq.smoothie.dto.reponse;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoleResponse {
    private Long roleId;
    private String roleName;
    private String description;
    private boolean active;
}