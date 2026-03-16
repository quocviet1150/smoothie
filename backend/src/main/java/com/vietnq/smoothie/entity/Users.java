package com.vietnq.smoothie.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "USERS")
public class Users implements Serializable {

    private static final long serialVersionUID = 8707733440607109719L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "userId")
    private Long userId;

//    @Column(name = "firstName", nullable = false, columnDefinition = "NVARCHAR(50)")
//    private String firstName;
//
//    @Column(name = "lastName", nullable = false, columnDefinition = "NVARCHAR(50)")
//    private String lastName;

    @Column(name = "email", length = 100, unique = true)
    private String email;

    @Column(name = "username", length = 50, unique = true)
    private String username;

    @Column(name = "password", nullable = false)
    private String password;

//    @Column(name = "birthDate", columnDefinition = "NVARCHAR(50)")
//    private String birthDate;

    @Column(name = "isActive", nullable = false)
    private boolean active;

    @Column(name = "isLocked", nullable = false)
    private boolean locked;

    @Column(name = "failedAttempt")
    private Integer failedAttempt;

    @Column(name = "createdDate")
    private Date createdDate;

    @Column(name = "updatedDate")
    private Date updatedDate;

    @Column(name = "phoneNumber", length = 15, unique = true)
    private String phoneNumber;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "userId"),
            inverseJoinColumns = @JoinColumn(name = "roleId")
    )
    private Set<Roles> roles;
}
