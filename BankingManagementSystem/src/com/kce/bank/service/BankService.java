package com.kce.bank.service;

import java.util.Scanner;
import com.kce.bank.model.*;   

public class BankService {
    private String name;
    private String accNo;
    private double balance;
    private double loan;
    private boolean hasAcc = false;

    Scanner sc = new Scanner(System.in);

    public void openAccount(){
    	
        if(hasAcc){
        	
            System.out.println("Account already exists!");
            return;
        }
        System.out.print("Enter name: ");
        name = sc.nextLine();
        
        System.out.print("Enter account no: ");
        accNo = sc.nextLine();
        
        System.out.print("Enter deposit: ");
        balance = sc.nextDouble();
        sc.nextLine();
        
        hasAcc = true;
        System.out.println("Account created.\n");
    }

    public void depositMoney(){
        if(!hasAcc){
            System.out.println("No account found.");
            return;
        }
        System.out.print("Enter amount: ");
        double amt = sc.nextDouble();
        balance += amt;

        DepositTransaction dt = new DepositTransaction(accNo, amt);
        dt.printReceipt();
        
        System.out.println("Balance after deposit: " + balance);
    }

    public void withdrawMoney(){
        if(!hasAcc){
            System.out.println("No account found.");
            return;
        }
        System.out.print("Enter amount: ");
        double amt = sc.nextDouble();

        if(amt > balance){
        	
            System.out.println("Not enough balance.");
        } 
        else {
            balance -= amt;

            WithdrawalTransaction wt = new WithdrawalTransaction(accNo, amt);
            wt.printReceipt();
            
            System.out.println("Balance after withdrawal: " + balance);
        }
    }

    public void applyLoan(){
        if(!hasAcc){
            System.out.println("No account found.");
            return;
        }
        System.out.print("Enter loan amount: ");
        double amt = sc.nextDouble();

        boolean approved = amt <= balance * 2; 
        if(approved){
            loan = amt;
        }

      
        Loan loanObj = new Loan(accNo, amt, approved);
        loanObj.printReceipt();
    }

    public void displayAccountDetails(){
    	
        if(!hasAcc){
        	
            System.out.println("No account found.");
            return;
        }
        System.out.println("\n   Account Details ");
        System.out.println("Name: " + name);
        System.out.println("Acc No: " + accNo);
        System.out.println("Balance: " + balance);
        System.out.println("Loan: " + loan);
    }
}
