package com.tapajyoti.spring_ai_learning.controller;

import com.tapajyoti.spring_ai_learning.service.StreamingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/stream")
public class StreamingController {

    private final StreamingService streamingService;

    public StreamingController(StreamingService streamingService) {
        this.streamingService = streamingService;
    }

    /**
     * Exact implementation as shown in the video:
     * Endpoint: /api/stream/stream-chat?q=Tell me a story
     */
    @GetMapping("/stream-chat")
    public ResponseEntity<Flux<String>> streamChat(
            @RequestParam("q") String query
    ) {
        return ResponseEntity.ok(this.streamingService.streamResponse(query));
    }
}
