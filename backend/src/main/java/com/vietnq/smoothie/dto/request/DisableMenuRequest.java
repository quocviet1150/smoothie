package com.vietnq.smoothie.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DisableMenuRequest {
    private Long menuId;
    private Boolean active;
}