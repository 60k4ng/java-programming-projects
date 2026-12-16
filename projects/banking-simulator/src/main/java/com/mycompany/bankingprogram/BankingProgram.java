/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bankingprogram;
import java.util.Scanner;
/**
 *
 * @author User
 */
public class BankingProgram 
{
static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) 
    {
        
        
        //declare variables
        int choice;
        boolean isRunning = true;
        double balance = 965.99;
        
        
        
        
        while(isRunning)
        {
        //display menu
        System.out.println("***************");
        System.out.println("BANKING PROGRAM");
        System.out.println("***************");
        System.out.println("1. SHOW BALANCE ");
        System.out.println("2. DEPOSIT CASH ");
        System.out.println("3. WITHDRAW CASH ");
        System.out.println("4. EXIT ");
        System.out.println("***************");
        
        //prompt user
        System.out.print("CHOOSE AN OPTION (1-4): ");
        choice = scanner.nextInt();
        System.out.println("***************");
        //switch statement (conditions)
        switch(choice){
            case 1 -> showBalance(balance);
            case 2 -> balance += depositCash();
            case 3 -> balance -= withdrawCash(balance);
            case 4 -> isRunning = false;
            default -> System.out.println("INVALID CHOICE");
        }
        System.out.println("THANK YOU! HAVE A GOOD DAY!");
        
        }
        
        scanner.close();
    }
    
    //methods
    static void showBalance(double balance){ //void because it doesnt calculate anything, just prints
       System.out.println("R" + balance);
    }
    
    static double depositCash(){ // double because the method returns a double value
        double depositAmount;
        
        System.out.print("ENTER DEPOSIT AMOUNT: ");
        depositAmount = scanner.nextDouble();
        
        if (depositAmount < 0){
            System.out.println("INVALID AMOUNT");
            
            return 0;
        }
        else{
            return depositAmount;
        }  
    }
    
    static double withdrawCash(double balance){ // double because the method returns a double value
       double withdrawalAmount;
       
       System.out.print("ENTER WITHDRAWAL AMOUNT: ");
       withdrawalAmount = scanner.nextDouble();
       
       if (withdrawalAmount > balance || withdrawalAmount < 0){
           System.out.println("INSUFFICIENT FUNDS OR INVALID AMOUNT.");
           return 0;
       }
       else{
           return withdrawalAmount;
       }
    }
    
    
    
    
}
