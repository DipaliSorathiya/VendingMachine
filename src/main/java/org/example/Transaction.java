package org.example;

public class Transaction {

            Item item;
            int balance;
            PaymentStrategy paymentMode;

            Transaction(Item item) {
                this.item = item;
                this.paymentMode = paymentMode;
                this.balance = 0;
            }
}
