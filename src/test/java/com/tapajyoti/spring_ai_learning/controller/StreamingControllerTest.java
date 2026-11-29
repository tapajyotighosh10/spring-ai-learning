package com.tapajyoti.spring_ai_learning.controller;

import com.tapajyoti.spring_ai_learning.service.StreamingService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import reactor.core.publisher.Flux;

import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.asyncDispatch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.request;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
@DisplayName("SPEC-003: Streaming Controller Contract Tests")
class StreamingControllerTest {

    private MockMvc mockMvc;

    @Mock
    private StreamingService streamingService;

    @InjectMocks
    private StreamingController streamingController;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(streamingController).build();
    }

    @Test
    @DisplayName("GET /api/stream/stream-chat returns 200 and streams String Flux")
    void streamChat_shouldReturnFluxString() throws Exception {
        Flux<String> mockStream = Flux.just("Coding ", "is ", "fun!");
        Mockito.when(streamingService.streamResponse(eq("hello")))
                .thenReturn(mockStream);

        MvcResult mvcResult = mockMvc.perform(get("/api/stream/stream-chat").param("q", "hello"))
                .andExpect(request().asyncStarted())
                .andReturn();

        mockMvc.perform(asyncDispatch(mvcResult))
                .andExpect(status().isOk())
                .andExpect(content().string("Coding is fun!"));
    }
}
