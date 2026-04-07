package com.example.demo.configuration;

import dev.langchain4j.model.anthropic.AnthropicChatModel;
import dev.langchain4j.model.chat.ChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.StringUtils;

@Configuration
public class AnthropicChatModelConfiguration {

	@Bean
	public ChatModel chatModel(
			@Value("${langchain4j.anthropic.chat-model.api-key:}") String apiKey,
			@Value("${langchain4j.anthropic.chat-model.model-name:claude-sonnet-4-20250514}") String modelName) {
		if (!StringUtils.hasText(apiKey)) {
			throw new IllegalStateException(
					"Set langchain4j.anthropic.chat-model.api-key in application.properties (paste sk-ant-...) "
							+ "or export ANTHROPIC_API_KEY and reference it with ${ANTHROPIC_API_KEY}.");
		}
		return AnthropicChatModel.builder()
				.apiKey(apiKey.trim())
				.modelName(modelName.trim())
				.build();
	}
}
