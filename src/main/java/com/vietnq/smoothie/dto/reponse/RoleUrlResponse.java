package com.vietnq.smoothie.dto.reponse;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoleUrlResponse {
    private Long roleUrlId;
    private Long roleId;
    private String roleName;
    private String urlPattern;
    private String httpMethod;
    private boolean active;
}