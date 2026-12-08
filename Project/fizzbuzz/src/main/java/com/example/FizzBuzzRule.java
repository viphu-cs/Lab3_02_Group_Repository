package com.example;

public class FizzBuzzRule implements Rule{

    @Override
    public String getOutput() {
        // TODO Auto-generated method stub
        return "FizzBuzz";
    }

    @Override
    public boolean matches(int number) {
        // TODO Auto-generated method stub
        return number % 3 == 0 && number % 5 == 0;
    }
  
}
