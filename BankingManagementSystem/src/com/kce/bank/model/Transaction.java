package com.kce.bank.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Transaction {
    protected String accNo;
    protected double amt;
    protected LocalDateTime date;  

    public Transaction(String accNo, double amt){
        this.accNo = accNo;
        this.amt = amt;
        this.date = LocalDateTime.now();  
    }

    public abstract void process();

    public void printReceipt() {
    	
        System.out.println("\nTransaction Receipt");
        System.out.println("Date: " + date.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")));
        System.out.println("Account: " + accNo);
        System.out.println("Amount: " + amt);
        System.out.println("Type: " + this.getClass().getSimpleName());
    }
}
