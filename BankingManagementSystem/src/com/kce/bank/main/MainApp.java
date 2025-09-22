package com.kce.bank.main;

import java.util.Scanner;
import com.kce.bank.service.BankService;

public class MainApp {
    public static void main(String[] args) {
    	
        Scanner sc = new Scanner(System.in);
        BankService bank = new BankService();
        int ch;

        do {
            System.out.println("Banking System \n");
            System.out.println("1. Open Account");
            System.out.println("2. Deposit Amount");
            System.out.println("3. Withdraw");
            System.out.println("4. Apply Loan");
            System.out.println("5. Display Account Details");
            System.out.println("6. Exit");
            System.out.print("\nEnter choice: ");
            ch = sc.nextInt();

            switch(ch){
                case 1:
                	bank.openAccount(); 
                    break;
                case 2:
                	bank.depositMoney();
                    break;
                case 3:
                	bank.withdrawMoney(); 
                    break;
                case 4: 
                	bank.applyLoan();
                    break;
                case 5: 
                	bank.displayAccountDetails();
                    break;
                case 6:
                	System.out.println("Exiting..."); 
                    break;
                default: 
                	System.out.println("Invalid choice");
            }
            
        }while(ch!=6);
        
        sc.close();
    }
}
