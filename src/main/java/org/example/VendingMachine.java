package org.example;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


public class VendingMachine {
    private final Map<String,Item> inventory = new ConcurrentHashMap<>();
    Map<String,Transaction> transactions = new ConcurrentHashMap<>();

    /* Register Item*/
    public synchronized void registerItem(String code, String name, int price, int qty) {
         inventory.put(code,new Item(code,name,price,qty));
    }

    /* Display Items */
    public void displayItems() {
        inventory.values().forEach(i ->
                System.out.println(i.code +":" + i.name + "(" + i.price + ") [" + i.stock + "left]" ));
    }

    /* Select Item
    *  Item C01 Selected. Current Balance: 0. Remaining: 25.*/
    public synchronized void selectItem(String itemCode, String user,PaymentStrategy paymentMode) {

        Item item = inventory.get(itemCode);

        if(item == null || item.stock ==0)  {
            System.out.println("Item unavailable");
        }

        transactions.put(user,new Transaction(item));
        System.out.println("Item "+itemCode + " Selected. Current Balance: 0. Remaining: "+item.price);
    }

    /* Insert Money
    * Balance Updated: 10. Remaining: 15. */
    public void insertMoney(int amount, String user) {
        Transaction tx = transactions.get(user);
        if(tx == null) {
            System.out.println("No active transaction");
            return;
        }

        tx.balance += amount;
        int remaining = tx.item.price - tx.balance;
        System.out.println("Balance Updated: "+tx.balance +". Remaining: " + Math.max(remaining,0));
    }

    /* Dispense  item */
    /* Dispensing Coke... Change Returned: 5. Transaction Complete. */
    public synchronized void dispense(String user) {
        Transaction tx = transactions.get(user);
        if(tx == null) {
            System.out.println("No active transaction");
            return;
        }
        if(tx.balance < tx.item.price) {
            System.out.println("Insufficient balance. Remaining: " + (tx.item.price - tx.balance));
            return;
        }
        tx.item.stock--;
        int change = tx.balance - tx.item.price;
        System.out.println("Dispensing "+tx.item.name + ". Change returned: "+change);
        transactions.remove(user);
    }

    /* Cancel item */
    public synchronized void cancel(String user){
        Transaction tx = transactions.remove(user);
        if(tx!=null) {
            System.out.println("Transaction cancelled. Refund: "+ tx.balance);
        }
    }



}
