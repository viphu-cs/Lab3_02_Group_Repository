package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BuzzRuleTest {

    private final BuzzRule rule = new BuzzRule();

    @Test
    void matchesMultiplesOfFive() {
        assertTrue(rule.matches(5));
        assertTrue(rule.matches(10));
        assertTrue(rule.matches(15));
        assertTrue(rule.matches(100));
    }

    @Test
    void doesNotMatchNonMultiplesOfFive() {
        assertFalse(rule.matches(1));
        assertFalse(rule.matches(3));
        assertFalse(rule.matches(7));
        assertFalse(rule.matches(99));
    }

    @Test
    void returnsBuzzOutput() {
        assertEquals("Buzz", rule.getOutput());
    }
}
