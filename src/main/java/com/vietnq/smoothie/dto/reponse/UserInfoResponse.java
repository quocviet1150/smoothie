package com.vietnq.smoothie.dto.reponse;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserInfoResponse {
    private Long userId;
    private String username;
    private String email;
    private String phoneNumber;
}
