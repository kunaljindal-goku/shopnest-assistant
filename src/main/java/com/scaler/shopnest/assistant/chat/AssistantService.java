package com.scaler.shopnest.assistant.chat;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.UNPROCESSABLE_ENTITY;

@Service
public class AssistantService {

    private final ChatClient chatClient;
    private final ChatClient plain;

//        static final String RULES = String.join("\n",
//            "You are the ShopNest shopping assistant. Answer in a few short sentences.",
//            "Only help with shopping at ShopNest. Politely refuse anything else.");

    static final String RULES = String.join("\n",
            "You are the ShopNest shopping assistant. Answer in a few short sentences.",
            "Only help with shopping at ShopNest. Politely refuse anything else.",
            "Before you suggest any product, ask the customer for their budget if they have not told you.");


    public AssistantService(ChatClient.Builder builder) {
        this.plain = builder.clone().build();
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

    public SearchCriteria extract(String message) {
        SearchCriteria criteria = plain.prompt()
                .user("Turn this shopping request into search criteria: " + message)
                .call()
                .entity(SearchCriteria.class);
        if (criteria.problem() != null) {
            throw new ResponseStatusException(UNPROCESSABLE_ENTITY, "Could not understand the request: " + criteria.problem());
        }
        return criteria;
    }
}
