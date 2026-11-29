package com.tapajyoti.spring_ai_learning.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class PromptService {

    private final ChatClient chatClient;

    // Load the .st template from src/main/resources/prompts/
    @Value("classpath:/prompts/system-prompt.st")
    private Resource systemPromptResource;

    public PromptService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    /**
     * Approach 1: System prompt from a template file (.st) with variables.
     * This is the recommended industry standard for reusable prompts.
     */
    public String getAnswerWithTemplate(String userMessage, String assistantName, String topic) {
        return chatClient.prompt()
                .system(s -> s.text(systemPromptResource)
                              .params(Map.of(
                                      "name", assistantName,
                                      "topic", topic
                              )))
                .user(userMessage)
                .call()
                .content();
    }

    /**
     * Approach 2: Simple inline system prompt string.
     * Great for quick, fixed roles without external files.
     */
    public String getAnswerWithInlineRole(String userMessage, String role) {
        return chatClient.prompt()
                .system("You are a " + role + ". Give clear, concise answers.")
                .user(userMessage)
                .call()
                .content();
    }
}

