package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FizzBuzzRuleTest {

    private final FizzBuzzRule rule = new FizzBuzzRule();

    @Test
    void matchesReturnsTrueForMultiplesOfThreeAndFive() {
        assertTrue(rule.matches(15));
        assertTrue(rule.matches(30));
        assertTrue(rule.matches(90));
    }

    @Test
    void matchesReturnsFalseForOtherNumbers() {
        assertFalse(rule.matches(1));
        assertFalse(rule.matches(3));
        assertFalse(rule.matches(5));
    }

    @Test
    void getOutputReturnsFizzBuzz() {
        assertEquals("FizzBuzz", rule.getOutput());
    }
}