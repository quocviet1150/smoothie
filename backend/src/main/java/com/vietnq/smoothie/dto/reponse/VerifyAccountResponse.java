package com.vietnq.smoothie.dto.reponse;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class VerifyAccountResponse {
    private Long userId;
    private String username;
    private boolean active;
}