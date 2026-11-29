package com.tapajyoti.spring_ai_learning.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.repository.jdbc.JdbcChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.stereotype.Service;

import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

@Service
public class AdvisorService {

    private final ChatClient chatClient;
    private final ChatMemory chatMemory;

    public AdvisorService(
            ChatClient.Builder chatClientBuilder,
            JdbcChatMemoryRepository jdbcChatMemoryRepository) {
        // 1. Persist the last 10 messages per conversation in PostgreSQL
        this.chatMemory = MessageWindowChatMemory.builder()
                .chatMemoryRepository(jdbcChatMemoryRepository)
                .maxMessages(10)
                .build();

        // 2. Configure ChatClient with default Advisors:
        //    - MessageChatMemoryAdvisor: manages multi-turn conversation memory
        //    - SimpleLoggerAdvisor: logs incoming requests and outgoing LLM responses
        this.chatClient = chatClientBuilder
                .defaultAdvisors(
                        MessageChatMemoryAdvisor.builder(chatMemory).build(),
                        new SimpleLoggerAdvisor()
                )
                .build();
    }

    /**
     * Sends a message to the AI with memory preserved for the given conversationId.
     *
     * @param conversationId Unique session ID (e.g. "user-123")
     * @param userMessage    The message/prompt
     * @return AI reply with conversation context
     */
    public String chatWithMemory(String conversationId, String userMessage) {
        return chatClient.prompt()
                .user(userMessage)
                .advisors(advisorSpec -> advisorSpec.param(CONVERSATION_ID, conversationId))
                .call()
                .content();
    }

    public void clearSession(String conversationId) {
        chatMemory.clear(conversationId);
    }
}
