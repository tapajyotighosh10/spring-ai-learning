package com.tapajyoti.spring_ai_learning.controller;

import com.tapajyoti.spring_ai_learning.service.AdvisorService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sessions")
public class UserSessionController {

    private final AdvisorService advisorService;

    public UserSessionController(AdvisorService advisorService) {
        this.advisorService = advisorService;
    }

    /**
     * Chat as a specific user session.
     *
     * Example:
     * GET /api/sessions/chat?userId=user-a&message=My name is Amit
     * GET /api/sessions/chat?userId=user-a&message=What is my name?
     * GET /api/sessions/chat?userId=user-b&message=What is my name?
     */
    @GetMapping("/chat")
    public String chat(
            @RequestParam String userId,
            @RequestParam String message) {
        return advisorService.chatWithMemory(userId, message);
    }

    @DeleteMapping("/{userId}")
    public String clearSession(@PathVariable String userId) {
        advisorService.clearSession(userId);
        return "Cleared session for user: " + userId;
    }
}
