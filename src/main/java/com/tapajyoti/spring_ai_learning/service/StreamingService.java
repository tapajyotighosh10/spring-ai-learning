package com.tapajyoti.spring_ai_learning.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class StreamingService {

    private final ChatClient chatClient;

    public StreamingService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    /**
     * Stream responses chunk-by-chunk in real-time as tokens are generated.
     *
     * @param userMessage Prompt from user
     * @return Flux of text tokens
     */
    public Flux<String> streamResponse(String userMessage) {
        return chatClient.prompt()
                .user(userMessage)
                .stream()     // Modern reactive streaming API
                .content();   // Emits chunks as Flux<String>
    }
}

