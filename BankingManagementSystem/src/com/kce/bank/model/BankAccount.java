package com.kce.bank.model;

public abstract class BankAccount {
	
    protected String accNo;
    protected double balance;

    public BankAccount(String accNo, double balance){
        this.accNo = accNo;
        this.balance = balance;
    }

    public String getAccNo(){ 
    	return accNo;
    	}
    
    public double getBalance(){
    	return balance; 
    	
    	}

    public abstract void deposit(double amt);
    public abstract void withdraw(double amt);
}
