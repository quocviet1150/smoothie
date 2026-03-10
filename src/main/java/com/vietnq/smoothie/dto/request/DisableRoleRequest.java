package com.vietnq.smoothie.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DisableRoleRequest {
    private Long roleId;
    private Boolean active;
}