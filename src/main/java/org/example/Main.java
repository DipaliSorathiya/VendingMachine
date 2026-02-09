package org.example;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {

        VendingMachine vm = new VendingMachine();

        vm.registerItem("C01","Coke",25,5);
        vm.registerItem("BO2","Water",10,2);
        vm.registerItem("A01","Bread",40,3);

        vm.displayItems();

        // cash user
        vm.selectItem("C01","U01",new CashPayment());
        vm.insertMoney(10,"U01");
        vm.insertMoney(20,"U01");
        vm.dispense("U01");

        // upi user
        vm.selectItem("C01","U02",new UPIPayment("dipali@upi"));
        vm.insertMoney(20,"U02");
        vm.dispense("U02");







    }
}