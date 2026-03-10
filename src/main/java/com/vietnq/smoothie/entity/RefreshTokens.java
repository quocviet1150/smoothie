package com.vietnq.smoothie.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "REFRESHTOKENS")
public class RefreshTokens implements Serializable {

    private static final long serialVersionUID = 5967897111490175322L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long roleId;

    @Column(name = "token", nullable = false)
    private String token;

    @Column(name = "expiryDate", nullable = false)
    private Date expiryDate;

    @ManyToOne
    private Users user;
}
