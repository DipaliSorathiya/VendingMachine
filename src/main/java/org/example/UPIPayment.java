package org.example;

public class UPIPayment implements  PaymentStrategy{

    private final String upiId;

    UPIPayment(String upiId) {
        this.upiId = upiId;
    }
    @Override
    public boolean pay(int amount) {
        System.out.println("Processing UPI payment of "+amount + " via "+upiId);
        return true;
    }

    @Override
    public String getMode() {
        return "UPI";
    }
}
