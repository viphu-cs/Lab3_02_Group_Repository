package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FizzRuleTest {

    private final FizzRule rule = new FizzRule();

    @Test
    void matchesReturnsTrueForMultiplesOfThree() {
        assertTrue(rule.matches(3));
        assertTrue(rule.matches(6));
        assertTrue(rule.matches(15));
        assertTrue(rule.matches(0));
        assertTrue(rule.matches(-3));
    }

    @Test
    void matchesReturnsFalseForNonMultiplesOfThree() {
        assertFalse(rule.matches(1));
        assertFalse(rule.matches(2));
        assertFalse(rule.matches(5));
    }

    @Test
    void getOutputReturnsFizz() {
        assertEquals("Fizz", rule.getOutput());
    }
}
