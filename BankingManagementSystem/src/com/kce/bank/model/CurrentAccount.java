package com.kce.bank.model;

public class CurrentAccount extends BankAccount {
	
    public CurrentAccount(String accNo, double balance){
        super(accNo, balance);
    }

    public void deposit(double amt)
    {
        balance += amt;
    }

    public void withdraw(double amt){
        if(amt <= balance)
        {
            balance -= amt;
        }
    }
}
