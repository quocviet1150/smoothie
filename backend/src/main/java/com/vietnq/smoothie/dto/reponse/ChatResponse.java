package com.vietnq.smoothie.dto.reponse;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ChatResponse implements Serializable {
    private static final long serialVersionUID = -3654840850821002242L;

    private String reply;
}
