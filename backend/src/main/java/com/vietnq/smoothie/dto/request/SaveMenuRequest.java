package com.vietnq.smoothie.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SaveMenuRequest {
    private Long menuId;
    private String menuName;
    private String menuCode;
    private String path;
    private String icon;
    private Integer sortOrder;
    private Boolean visible;
    private Long parentMenuId;
}