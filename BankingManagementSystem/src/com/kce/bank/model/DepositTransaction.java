package com.kce.bank.model;

public class DepositTransaction extends Transaction {
    public DepositTransaction(String accNo, double amt) {
        super(accNo, amt);
    }

    @Override
    public void process() {
        System.out.println("Depositing " + amt + " into account " + accNo);
    }

    @Override
    public void printReceipt() {
    	
        super.printReceipt();
        System.out.println("Status: Deposit Successful!");
    }
}
