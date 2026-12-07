package com.example;

import java.util.ArrayList;
import java.util.List;

public class FizzBuzzGame {
    private final List<Rule> rules;

    public FizzBuzzGame() {
        this.rules = List.of(
            new FizzBuzzRule(),
            new FizzRule(),
            new BuzzRule()
        );
    }

    public String evaluate(int number) {
        for (Rule rule : rules) {
            if (rule.matches(number)) {
                return rule.getOutput();
            }
        }
        return String.valueOf(number);
    }

    public List<String> generateRange(int start, int end) {
        List<String> results = new ArrayList<>();
        for (int i = start; i <= end; i++) {
            results.add(evaluate(i));
        }
        return results;
    }
}
