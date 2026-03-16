package com.vietnq.smoothie.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SaveUserRoleRequest {
    private Long userId;
    private Long roleId;
}