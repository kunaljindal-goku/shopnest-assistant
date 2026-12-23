package com.scaler.shopnest.assistant;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PriceFromText {

    public static void main(String[] args) {
        String message = """
                hey i need some cheap 15 inch laptop for college, budget is around 600 bucks max
                """;
        // Rule 1: the first number in the message is the budget
        Matcher number = Pattern.compile("\\d+").matcher(message);
        System.out.println(number.find() ? "budget = " + number.group() : "no budget found");
    }
}
