package com.lifelineai.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.lifelineai.ai.AIProvider;
import com.lifelineai.ai.DemoAIProvider;
import com.lifelineai.ai.HttpAIProvider;
import com.lifelineai.service.AIService;
import com.lifelineai.service.impl.AIServiceImpl;

@Configuration
public class AiConfig {

    @Bean
    public AIProvider aiProvider() {
        String provider = System.getenv("AI_PROVIDER");
        if (provider != null && provider.equalsIgnoreCase("http")) {
            String base = System.getenv("AI_BASE_URL");
            String key = System.getenv("AI_API_KEY");
            if (base != null && !base.isEmpty()) {
                return new HttpAIProvider(base, key);
            }
        }
        // Default to deterministic demo provider
        return new DemoAIProvider();
    }

    @Bean
    public AIService aiService(AIProvider provider) {
        return new AIServiceImpl(provider);
    }
}
