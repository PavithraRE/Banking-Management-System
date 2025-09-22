package com.kce.bank.model;

public class Loan extends Transaction {
    private boolean approved;

    public Loan(String accNo, double amt, boolean approved) {
    	
         super(accNo, amt);
        
         this.approved = approved;
         
    }

    @Override
    public void process() {
        if (approved) {
        	
            System.out.println("Loan of " + amt + " sanctioned for account " + accNo);
        } 
        else
        {
            System.out.println("Loan request for " + amt + " denied for account " + accNo);
        }
    }

    @Override
    public void printReceipt() {
    	
        super.printReceipt();
        System.out.println("Status: " + (approved ? "\nApproved " : "\nRejected "));
    }
}
