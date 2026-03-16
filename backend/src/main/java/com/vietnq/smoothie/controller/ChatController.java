package com.vietnq.smoothie.controller;

import com.vietnq.smoothie.dto.reponse.ChatResponse;
import com.vietnq.smoothie.dto.reponse.Response;
import com.vietnq.smoothie.dto.request.ChatRequest;
import com.vietnq.smoothie.dto.request.Message;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/chat")
public class ChatController {

    @PostMapping("/chat")
    public Response chat(@RequestBody ChatRequest request) {
        Response response = new Response();
        String reply = "vietnq";
        ChatResponse chatResponse = new ChatResponse(reply);
        response.setResult(true);
        List<Message> messages = new ArrayList<>();
        messages.add(new Message("E0001", Message.MessageTye.ERROR));
        response.setMessages(messages);
//        response.getOutputInfo().put("chat", chatResponse);
        return response;
    }
}
