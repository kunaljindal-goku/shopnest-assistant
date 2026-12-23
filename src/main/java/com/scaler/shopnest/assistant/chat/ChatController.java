package com.scaler.shopnest.assistant.chat;

import com.scaler.shopnest.assistant.catalog.CatalogClient;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ChatController {

    private final AssistantService assistant;
    private final CatalogClient catalogClient;

    record ChatRequest(String message) {}

    record ChatReply(String answer) {}

    record Found(SearchCriteria criteria, List<CatalogClient.Product> products) {}

    @PostMapping("/chat")
    public ChatReply chat(@RequestBody ChatRequest body) {
        return new ChatReply(assistant.ask(body.message()));
    }

    @PostMapping("/find")
    public Found find(@RequestBody ChatRequest body) {
        // Step 1: message -> SearchCriteria DTO
        SearchCriteria criteria = assistant.extract(body.message());

        // step 2
        return new Found(criteria,
                catalogClient.search(criteria.query(),
                        criteria.maxPrice()));
    }
}
