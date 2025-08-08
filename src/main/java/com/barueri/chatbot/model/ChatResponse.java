package com.barueri.chatbot.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


public class ChatResponse {
    private String reply;

    public String getReply() {
        return reply;
    }

    public void setReply(String reply) {
        this.reply = reply;
    }

    public ChatResponse(String reply) {
        this.reply = reply;
    }
}
