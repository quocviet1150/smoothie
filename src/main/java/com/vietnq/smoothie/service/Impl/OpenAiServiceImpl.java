package com.vietnq.smoothie.service.Impl;

import com.openai.client.OpenAIClient;
import com.openai.models.ChatModel;
import com.openai.models.responses.Response;
import com.openai.models.responses.ResponseCreateParams;
import com.vietnq.smoothie.service.OpenAiService;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class OpenAiServiceImpl implements OpenAiService {

    private final OpenAIClient client;

    public OpenAiServiceImpl(OpenAIClient client) {
        this.client = client;
    }

    @Override
    public String chat(String userMessage) {
        ResponseCreateParams params = ResponseCreateParams.builder()
                .model(ChatModel.GPT_4_1_MINI)
                .input(userMessage)
                .build();

        Response response = client.responses().create(params);

        String text = response.output().stream()
                .flatMap(item -> item.message().stream())
                .flatMap(message -> message.content().stream())
                .flatMap(content -> content.outputText().stream())
                .map(outputText -> outputText.text())
                .collect(Collectors.joining());

        return text.isBlank() ? "(Không có nội dung trả về)" : text;
    }
}
