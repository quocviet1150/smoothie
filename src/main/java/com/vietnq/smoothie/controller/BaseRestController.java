package com.vietnq.smoothie.controller;

import com.vietnq.smoothie.dto.reponse.Response;
import com.vietnq.smoothie.dto.request.Message;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class BaseRestController {
    private Logger logger;

    public BaseRestController() {
        logger = LoggerFactory.getLogger(this.getClass());
    }

    protected Response success(String key, Object data) {
        Response response = new Response();
        Map<String, Object> outputInfo = new HashMap<>();
        List<Message> messages = new ArrayList<>();

        response.setResult(true);
        outputInfo.put(key, data);
        if (data != null) {
            response.setOutputInfo(outputInfo);
        }
        response.setMessages(messages);

        return response;
    }

    protected Response error(String code) {
        Response response = new Response();
        List<Message> messages = new ArrayList<>();

        response.setResult(false);
        messages.add(new Message(code, Message.MessageTye.ERROR));

        response.setMessages(messages);

        return response;
    }
}
