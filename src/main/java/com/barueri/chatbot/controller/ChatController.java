package com.barueri.chatbot.controller;

import com.barueri.chatbot.model.ChatRequest;
import com.barueri.chatbot.model.ChatResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
@CrossOrigin(origins = "http://localhost:5173") // ajuste para a URL do seu frontend
public class ChatController {

    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request) {
        String userMessage = request.getMessage();

        // Aqui você faria a chamada para sua LLM/RAG
        String reply = "Você perguntou: \"" + userMessage + "\". "
                + "Em breve responderei com dados oficiais de Barueri.";

        return new ChatResponse(reply);
    }
}
