package com.example;

public class FizzRule implements Rule {

    @Override
    public String getOutput() {
        return "Fizz";
    }

    @Override
    public boolean matches(int number) {
        return number % 3 == 0;
    }
}
