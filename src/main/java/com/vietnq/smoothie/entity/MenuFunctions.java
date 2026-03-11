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
@Table(
        name = "MENUFUNCTIONS",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"menuId", "functionCode"})
        }
)
public class MenuFunctions implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "functionId")
    private Long functionId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "menuId", nullable = false)
    private Menus menu;

    @Column(name = "functionCode", nullable = false, length = 50)
    private String functionCode;

    @Column(name = "functionName", nullable = false, columnDefinition = "NVARCHAR(100)")
    private String functionName;

    @Column(name = "isActive", nullable = false)
    private boolean active = true;
}