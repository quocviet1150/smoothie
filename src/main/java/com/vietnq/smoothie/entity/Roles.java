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
@Table(name = "ROLES")
public class Roles implements Serializable {

    private static final long serialVersionUID = 1961320230376396881L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "roleId")
    private Long roleId;

    @Column(name = "roleName", length = 50, unique = true, nullable = false)
    private String roleName;

    @Column(name = "description", unique = true, nullable = false, columnDefinition = "NVARCHAR(100)")
    private String description;

    @Column(name = "isActive", nullable = false)
    private boolean active = true;
}
