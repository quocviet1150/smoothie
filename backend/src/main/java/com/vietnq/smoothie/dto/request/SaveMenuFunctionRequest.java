package com.vietnq.smoothie.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SaveMenuFunctionRequest {
    private Long functionId;
    private Long menuId;
    private String functionCode;
    private String functionName;
}