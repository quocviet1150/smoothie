package com.vietnq.smoothie.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {
    private String email;
    private String username;
    private String password;
    private String confirmPassword;
    private String phoneNumber;
    private String firstName;
    private String lastName;
}