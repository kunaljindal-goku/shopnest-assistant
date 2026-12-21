package com.scaler.shopnest.assistant.chat;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AssistantService {

    private final ChatClient chatClient;

//        static final String RULES = String.join("\n",
//            "You are the ShopNest shopping assistant. Answer in a few short sentences.",
//            "Only help with shopping at ShopNest. Politely refuse anything else.");

    static final String RULES = String.join("\n",
            "You are the ShopNest shopping assistant. Answer in a few short sentences.",
            "Only help with shopping at ShopNest. Politely refuse anything else.",
            "Before you suggest any product, ask the customer for their budget if they have not told you.");


    public AssistantService(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultSystem(RULES)
                .build();
    }

    public String ask(String prompt) {
        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}
