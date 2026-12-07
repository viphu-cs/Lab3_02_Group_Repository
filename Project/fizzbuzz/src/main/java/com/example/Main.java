package com.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        FizzBuzzGame game = new FizzBuzzGame();
        List<String> outputs = game.generateRange(1, 100);

        for (String output : outputs) {
            System.out.println(output);
        }
    }
}
