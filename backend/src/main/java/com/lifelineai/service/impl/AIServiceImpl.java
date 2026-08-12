package com.lifelineai.service.impl;

import org.springframework.stereotype.Service;

import com.lifelineai.ai.AIProvider;
import com.lifelineai.dto.ai.ChatRequest;
import com.lifelineai.dto.ai.ChatResponse;
import com.lifelineai.service.AIService;

@Service
public class AIServiceImpl implements AIService {

    private final AIProvider provider;

    public AIServiceImpl(AIProvider provider) {
        this.provider = provider;
    }

    @Override
    public ChatResponse chat(ChatRequest request) {
        String conv = request.getConversationId();
        String message = request.getMessage();
        String reply = provider.chat(conv, message);
        ChatResponse r = new ChatResponse();
        r.setConversationId(conv);
        r.setReply(reply);
        // mark fallback true when using Demo provider (if provider class name indicates demo)
        boolean isDemo = provider != null && provider.getClass().getSimpleName().toLowerCase().contains("demo");
        r.setFallback(isDemo || (reply != null && reply.toLowerCase().contains("deterministic demo response")));
        return r;
    }
}
