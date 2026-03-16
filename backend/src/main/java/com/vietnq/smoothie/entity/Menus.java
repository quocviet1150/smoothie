package com.vietnq.smoothie.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "MENUS")
public class Menus implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "menuId")
    private Long menuId;

    @Column(name = "menuCode", length = 50)
    private String menuCode;

    @Column(name = "menuName", nullable = false, columnDefinition = "NVARCHAR(100)")
    private String menuName;

    @Column(name = "path", nullable = false)
    private String path;

    @Column(name = "icon", length = 100)
    private String icon;

    @Column(name = "sortOrder")
    private Integer sortOrder;

    @Column(name = "isVisible", nullable = false)
    private boolean visible = true;

    @Column(name = "isActive", nullable = false)
    private boolean active = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parentMenuId")
    private Menus parentMenu;
}