package org.example;

public interface PaymentStrategy {
    boolean pay(int amount);
    String getMode();
}
