package com.example;

public class BuzzRule implements Rule{

  @Override
  public String getOutput() {
    // TODO Auto-generated method stub
    return "Buzz";
  }

  @Override
  public boolean matches(int number) {
    // TODO Auto-generated method stub
    return number % 5 == 0;
  }
  
}
