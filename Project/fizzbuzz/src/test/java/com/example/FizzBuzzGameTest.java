package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

class FizzBuzzGameTest {

    private final FizzBuzzGame game = new FizzBuzzGame();

    @Test
    void evaluateReturnsNumberAsStringWhenNoRuleMatches() {
        assertEquals("1", game.evaluate(1));
        assertEquals("2", game.evaluate(2));
        assertEquals("7", game.evaluate(7));
    }

    @Test
    void evaluateReturnsFizzForMultiplesOfThreeOnly() {
        assertEquals("Fizz", game.evaluate(3));
        assertEquals("Fizz", game.evaluate(6));
    }

    @Test
    void evaluateReturnsBuzzForMultiplesOfFiveOnly() {
        assertEquals("Buzz", game.evaluate(5));
        assertEquals("Buzz", game.evaluate(10));
    }

    @Test
    void evaluateReturnsFizzBuzzForMultiplesOfThreeAndFive() {
        assertEquals("FizzBuzz", game.evaluate(15));
        assertEquals("FizzBuzz", game.evaluate(30));
    }

    @Test
    void generateRangeReturnsExpectedSequence() {
        List<String> expected = List.of(
            "1", "2", "Fizz", "4", "Buzz",
            "Fizz", "7", "8", "Fizz", "Buzz",
            "11", "Fizz", "13", "14", "FizzBuzz"
        );
        assertEquals(expected, game.generateRange(1, 15));
    }

    @Test
    void generateRangeHandlesSingleAndEmptyRanges() {
        assertEquals(List.of("FizzBuzz"), game.generateRange(15, 15));
        assertEquals(List.of(), game.generateRange(5, 3));
    }
}
