package com.vietnq.smoothie.dto.reponse;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRoleResponse {
    private Long userId;
    private String username;
    private Long roleId;
    private String roleName;
}