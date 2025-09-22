package com.kce.bank.model;

public class WithdrawalTransaction extends Transaction {
    public WithdrawalTransaction(String accNo, double amt) {
        super(accNo, amt);
    }

    @Override
    public void process() {
     
        System.out.println("Withdrawing " + amt + " from account " + accNo);
    }

    @Override
    public void printReceipt() {
        super.printReceipt();
        System.out.println("Status: Withdrawal Successful!");
        
    }
}
