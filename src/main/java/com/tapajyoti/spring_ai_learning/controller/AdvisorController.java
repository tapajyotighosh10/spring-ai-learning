package com.tapajyoti.spring_ai_learning.controller;

import com.tapajyoti.spring_ai_learning.service.AdvisorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/advisors")
public class AdvisorController {

    private final AdvisorService advisorService;

    public AdvisorController(AdvisorService advisorService) {
        this.advisorService = advisorService;
    }

    /**
     * Endpoint to chat with memory.
     *
     * Example Step 1:
     * GET http://localhost:8080/api/advisors/chat?conversationId=session1&message=My name is Tapajyoti
     *
     * Example Step 2:
     * GET http://localhost:8080/api/advisors/chat?conversationId=session1&message=What is my name?
     * (The AI will answer "Your name is Tapajyoti" because of the Memory Advisor!)
     */
    @GetMapping("/chat")
    public String chat(
            @RequestParam(defaultValue = "default-session") String conversationId,
            @RequestParam(defaultValue = "Hello, my name is Tapajyoti") String message) {

        return advisorService.chatWithMemory(conversationId, message);
    }
}

