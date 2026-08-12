package com.lifelineai.service;

import com.lifelineai.dto.ai.ChatRequest;
import com.lifelineai.dto.ai.ChatResponse;

public interface AIService {
    ChatResponse chat(ChatRequest request);
}
