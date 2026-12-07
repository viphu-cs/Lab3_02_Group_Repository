package com.example;

public class BuzzRule implements Rule{

  @Override
  public String getOutput() {
    return "Buzz";
  }

  @Override
  public boolean matches(int number) {
    return number % 5 == 0;
  }
  
}
