package org.example;

public class CashPayment implements PaymentStrategy{
    @Override
    public boolean pay(int amount) {
        return true;
    }

    @Override
    public String getMode() {
        return "CASH";
    }
}
