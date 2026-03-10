package com.vietnq.smoothie.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SaveRoleUrlRequest {
    private Long roleUrlId;
    private Long roleId;
    private String urlPattern;
    private String httpMethod;
}