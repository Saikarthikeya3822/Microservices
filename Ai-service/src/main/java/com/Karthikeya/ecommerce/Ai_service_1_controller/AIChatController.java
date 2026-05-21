package com.Karthikeya.ecommerce.Ai_service_1_controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import com.Karthikeya.ecommerce.Ai_service_2_Model.AIChatRequest;
import com.Karthikeya.ecommerce.Ai_service_2_Model.AIResponse;
import com.Karthikeya.ecommerce.Ai_service_2_Model.AIStreamResponse;
import com.Karthikeya.ecommerce.Ai_service_3_ai_orchestration.AIChatService;

import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/springai")
public class AIChatController {

    private final AIChatService aiChatService;

    public AIChatController(
            AIChatService aiChatService) {

        this.aiChatService = aiChatService;
    }

    @PostMapping(
            value = "/chat",
            produces =
                    MediaType.TEXT_EVENT_STREAM_VALUE
    )
    public Flux<AIStreamResponse> chat(
            @RequestBody
            AIChatRequest request
    ) {

        return aiChatService
                .chat(request);
    }
}