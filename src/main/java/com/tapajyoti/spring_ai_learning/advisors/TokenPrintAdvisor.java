package com.tapajyoti.spring_ai_learning.advisors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;
import org.springframework.ai.chat.client.advisor.api.StreamAdvisor;
import org.springframework.ai.chat.client.advisor.api.StreamAdvisorChain;
import org.springframework.ai.chat.metadata.ChatResponseMetadata;
import org.springframework.ai.chat.metadata.Usage;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

/**
 * Custom Spring AI Advisor that logs token usage statistics
 * for both blocking (.call()) and streaming (.stream()) requests.
 */
@Component
public class TokenPrintAdvisor implements CallAdvisor, StreamAdvisor {

    private static final Logger log = LoggerFactory.getLogger(TokenPrintAdvisor.class);

    @Override
    public ChatClientResponse adviseCall(ChatClientRequest chatClientRequest, CallAdvisorChain callAdvisorChain) {
        // 1. Proceed with the next advisor in the chain to get the AI response
        ChatClientResponse chatClientResponse = callAdvisorChain.nextCall(chatClientRequest);

        // 2. Extract and print token usage metadata
        if (chatClientResponse != null && chatClientResponse.chatResponse() != null) {
            ChatResponseMetadata metadata = chatClientResponse.chatResponse().getMetadata();
            if (metadata != null && metadata.getUsage() != null) {
                Usage usage = metadata.getUsage();
                log.info("========== [TokenPrintAdvisor: Call] ==========");
                log.info("Prompt Tokens    : {}", usage.getPromptTokens());
                log.info("Completion Tokens: {}", usage.getCompletionTokens());
                log.info("Total Tokens     : {}", usage.getTotalTokens());
                log.info("===============================================");
            }
        }

        return chatClientResponse;
    }

    @Override
    public Flux<ChatClientResponse> adviseStream(ChatClientRequest chatClientRequest, StreamAdvisorChain streamAdvisorChain) {
        // 1. Call next in stream chain
        Flux<ChatClientResponse> chatClientResponseFlux = streamAdvisorChain.nextStream(chatClientRequest);

        // 2. Inspect streaming chunks for usage metadata
        return chatClientResponseFlux.doOnNext(response -> {
            if (response != null && response.chatResponse() != null) {
                ChatResponseMetadata metadata = response.chatResponse().getMetadata();
                if (metadata != null && metadata.getUsage() != null) {
                    Usage usage = metadata.getUsage();
                    if (usage.getTotalTokens() != null && usage.getTotalTokens() > 0) {
                        log.info("========== [TokenPrintAdvisor: Stream] ==========");
                        log.info("Total Tokens Streamed: {}", usage.getTotalTokens());
                        log.info("=================================================");
                    }
                }
            }
        });
    }

    @Override
    public String getName() {
        return this.getClass().getSimpleName();
    }

    @Override
    public int getOrder() {
        return 0; // Standard priority
    }
}

