package com.lifelineai.dto.ai;

public class ChatResponse {
    private String conversationId;
    private String reply;
    private boolean fallback;

    public ChatResponse() {}

    public String getConversationId() { return conversationId; }
    public void setConversationId(String conversationId) { this.conversationId = conversationId; }
    public String getReply() { return reply; }
    public void setReply(String reply) { this.reply = reply; }
    public boolean isFallback() { return fallback; }
    public void setFallback(boolean fallback) { this.fallback = fallback; }
}
