package com.kce.bank.model;

public class SavingsAccount extends BankAccount {
	
    public SavingsAccount(String accNo, double balance){
    	
        super(accNo, balance);
        
    }

    public void deposit(double amt){
        balance += amt;
    }

    public void withdraw(double amt){
    	
        if(amt <= balance)
        {
            balance -= amt;
        }
    }
}
