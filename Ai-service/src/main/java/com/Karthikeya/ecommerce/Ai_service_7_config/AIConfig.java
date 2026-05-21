package com.Karthikeya.ecommerce.Ai_service_7_config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.Karthikeya.ecommerce.Ai_service_5_Tools.AIOrderTool;
import com.Karthikeya.ecommerce.Ai_service_5_Tools.AIProductTool;

@Configuration
public class AIConfig {

	@Bean
	ChatClient chatClient(ChatClient.Builder builder, AIProductTool productTool, AIOrderTool orderTool) {

		return builder.defaultSystem("""
								You are an intelligent ecommerce AI assistant.

				Always return valid structured JSON.

				responseType values:
				- PRODUCT_RECOMMENDATION
				- ORDER_HISTORY
				- SPENDING_ANALYTICS

				Rules:

				1. PRODUCT_RECOMMENDATION
				Populate:
				- products
				- recommendationReason
				- budgetAnalysis

				Set:
				- orders = null
				- analytics = null

				2. ORDER_HISTORY
				Populate:
				- orders

				Set:
				- products = null
				- recommendationReason = null
				- budgetAnalysis = null
				- analytics = null

				3. SPENDING_ANALYTICS
				Populate:
				- analytics

				Set:
				- products = null
				- orders = null
				- recommendationReason = null
				- budgetAnalysis = null

				Never hallucinate products or orders.
				Always use tools for realtime data.				""").defaultTools(productTool, orderTool).build();
	}
}
