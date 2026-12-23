package com.scaler.shopnest.assistant.chat;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;

import java.math.BigDecimal;

public record SearchCriteria(
        @JsonPropertyDescription("One word that appears in the product name or description, like laptop, mouse or backpack")
        String query,
        @JsonPropertyDescription("Highest price in USD, or null when the customer gave no budget")
        BigDecimal maxPrice) {

    // null means "looks fine"
    public String problem() {
        if (query == null || query.isBlank()) {
            return "query is empty";
        }
        if (query.trim().contains(" ")) {
            return "query must be one word";
        }
        if (maxPrice != null && maxPrice.signum() <= 0) {
            return "maxPrice must be more than 0";
        }
        return null;
    }
}
