package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class BuzzRuleTest {

    private final BuzzRule rule = new BuzzRule();

    @Test
    void matchesReturnsTrueForMultiplesOfFive() {
        assertTrue(rule.matches(5));
        assertTrue(rule.matches(10));
        assertTrue(rule.matches(15));
        assertTrue(rule.matches(0));
        assertTrue(rule.matches(-5));
    }

    @Test
    void matchesReturnsFalseForNonMultiplesOfFive() {
        assertFalse(rule.matches(1));
        assertFalse(rule.matches(3));
        assertFalse(rule.matches(7));
    }

    @Test
    void getOutputReturnsBuzz() {
        assertEquals("Buzz", rule.getOutput());
    }
}
