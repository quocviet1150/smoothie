package com.vietnq.smoothie.dto.reponse;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MenuResponse {
    private Long menuId;
    private String menuName;
    private String path;
    private String icon;
    private Integer sortOrder;
    private boolean visible;
    private boolean active;
    private Long parentMenuId;
}