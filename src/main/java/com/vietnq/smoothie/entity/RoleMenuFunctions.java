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
        name = "ROLEMENUFUNCTIONS",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"roleId", "functionId"})
        }
)
public class RoleMenuFunctions implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "roleMenuFunctionId")
    private Long roleMenuFunctionId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "roleId", nullable = false)
    private Roles role;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "functionId", nullable = false)
    private MenuFunctions function;
}