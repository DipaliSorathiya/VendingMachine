package org.example;

public class CardPayment implements PaymentStrategy{

    private final String cardNumber;

    CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }
    @Override
    public boolean pay(int amount) {
        System.out.println("Processing Card payment of "+amount);
        return true;
    }

    @Override
    public String getMode() {
        return "CARD";
    }
}
