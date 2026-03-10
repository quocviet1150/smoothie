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
        name = "ROLEURLS",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"roleId", "urlPattern", "httpMethod"})
        }
)
public class RoleUrls implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "roleUrlId")
    private Long roleUrlId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "roleId", nullable = false)
    private Roles role;

    @Column(name = "urlPattern", length = 255, nullable = false)
    private String urlPattern;

    @Column(name = "httpMethod", length = 10, nullable = false)
    private String httpMethod;

    @Column(name = "isActive", nullable = false)
    private boolean active = true;
}