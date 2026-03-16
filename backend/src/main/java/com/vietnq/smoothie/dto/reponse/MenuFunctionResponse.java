package com.vietnq.smoothie.dto.reponse;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MenuFunctionResponse {
    private Long functionId;
    private Long menuId;
    private String menuName;
    private String functionCode;
    private String functionName;
    private boolean active;
}