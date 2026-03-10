package com.vietnq.smoothie.dto.reponse;

import com.vietnq.smoothie.dto.request.Message;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Response implements Serializable {
    private boolean result = false;
    private List<Message> messages = new ArrayList<>();
    Map<String, Object> outputInfo = new HashMap<>();
}
