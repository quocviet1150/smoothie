package com.vietnq.smoothie.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DisableRoleUrlRequest {
    private Long roleUrlId;
    private Boolean active;
}