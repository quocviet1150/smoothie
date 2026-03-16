package com.vietnq.smoothie.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DisableMenuFunctionRequest {
    private Long functionId;
    private Boolean active;
}