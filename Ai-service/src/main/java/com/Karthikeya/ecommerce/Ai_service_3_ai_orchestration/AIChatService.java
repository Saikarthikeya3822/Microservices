package com.Karthikeya.ecommerce.Ai_service_3_ai_orchestration;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import com.Karthikeya.ecommerce.Ai_service_2_Model.AIChatRequest;
import com.Karthikeya.ecommerce.Ai_service_2_Model.AIResponse;
import com.Karthikeya.ecommerce.Ai_service_2_Model.AIStreamResponse;
import com.Karthikeya.ecommerce.Ai_service_4_memory.ChatMemoryService;
import com.Karthikeya.ecommerce.Ai_service_4_memory.ChatMessage;
import com.Karthikeya.ecommerce.Ai_service_8_util.SecurityUtil;

import reactor.core.publisher.Flux;

@Service
public class AIChatService {

	private final ChatClient chatClient;

	private final ChatMemoryService chatMemoryService;

	public AIChatService(ChatClient chatClient, ChatMemoryService chatMemoryService) {

		this.chatClient = chatClient;

		this.chatMemoryService = chatMemoryService;
	}

	public Flux<AIStreamResponse> chat(
	        AIChatRequest request
	) {

	    String userId =
	            SecurityUtil.getUserId();

	    String conversationKey =
	            userId + ":" +
	            request.getConversationId();

	    List<ChatMessage> history =
	            chatMemoryService
	                    .getHistory(
	                            conversationKey
	                    );

	    StringBuilder contextBuilder =
	            new StringBuilder();

	    for (ChatMessage message
	            : history) {

	        contextBuilder
	                .append(
	                        message.getRole()
	                )
	                .append(": ")
	                .append(
	                        message.getContent()
	                )
	                .append("\n");
	    }

	    contextBuilder
	            .append("user: ")
	            .append(
	                    request.getMessage()
	            );

	    chatMemoryService.addMessage(
	            conversationKey,
	            new ChatMessage(
	                    "user",
	                    request.getMessage()
	            )
	    );

	    StringBuilder assistantResponse =
	            new StringBuilder();

	    return chatClient
	            .prompt()
	            .user(
	                    contextBuilder.toString()
	            )
	            .stream()
	            .content()
	            .map(content -> {

	                assistantResponse
	                        .append(content);

	                return new AIStreamResponse(
	                        "CONTENT",
	                        content
	                );
	            })
	            .doOnComplete(() -> {

	                chatMemoryService.addMessage(
	                        conversationKey,
	                        new ChatMessage(
	                                "assistant",
	                                assistantResponse.toString()
	                        )
	                );
	            });
	}
}