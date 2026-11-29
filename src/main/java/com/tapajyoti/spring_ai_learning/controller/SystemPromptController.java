package com.tapajyoti.spring_ai_learning.controller;

import com.tapajyoti.spring_ai_learning.service.PromptService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/prompts")
public class SystemPromptController {

    private final PromptService promptService;

    // Standard dependency injection via constructor
    public SystemPromptController(PromptService promptService) {
        this.promptService = promptService;
    }

    /**
     * Example 1: Using external .st template file.
     * URL: http://localhost:8080/api/prompts/template?message=What is a Class in Java?
     */
    @GetMapping("/template")
    public String askUsingTemplate(
            @RequestParam(defaultValue = "What is a Class in Java?") String message,
            @RequestParam(defaultValue = "JavaBuddy") String name,
            @RequestParam(defaultValue = "Java Programming") String topic) {

        return promptService.getAnswerWithTemplate(message, name, topic);
    }

    /**
     * Example 2: Using simple inline role.
     * URL: http://localhost:8080/api/prompts/role?message=Tell me about recursion&role=funny teacher
     */
    @GetMapping("/role")
    public String askUsingRole(
            @RequestParam(defaultValue = "Explain recursion simply") String message,
            @RequestParam(defaultValue = "friendly kindergarten teacher") String role) {

        return promptService.getAnswerWithInlineRole(message, role);
    }
}
