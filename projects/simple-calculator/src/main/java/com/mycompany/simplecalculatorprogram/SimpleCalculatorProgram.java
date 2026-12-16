/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.simplecalculatorprogram;
import java.util.Scanner;

/**
 *
 * @author User
 */
public class SimpleCalculatorProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        //declare variables
        int userChoice;
        double num1;
        double num2;
        double total;
        //Menu
        System.out.println("SIMPLE CALCULATOR PROGRAM");
        System.out.println("1. ADDITION");
        System.out.println("2. SUBTRACTION");
        System.out.println("3. DIVISION");
        System.out.println("4. MULTIPLICATION");
        System.out.print("ENTER AN OPTION (1-4): ");
        
        userChoice = scanner.nextInt();
        
        switch(userChoice){
            
            case 1:
                System.out.println("Enter your first number: ");
                num1 = scanner.nextDouble();
                System.out.println("Enter your second number: ");
                num2 = scanner.nextDouble();
                
                total = num1 + num2;
                System.out.println("Total = " + total);
                
                break;
            case 2:
                System.out.println("Enter your first number: ");
                num1 = scanner.nextDouble();
                System.out.println("Enter your second number: ");
                num2 = scanner.nextDouble();
                
                total = num1 - num2;
                System.out.println("Total = " + total);
                
                break;
            case 3:
                System.out.println("Enter your first number: ");
                num1 = scanner.nextDouble();
                System.out.println("Enter your second number: ");
                num2 = scanner.nextDouble();
                
                total = num1 / num2;
                System.out.println("Total = " + total);
                break;
                
            case 4:
                System.out.println("Enter your first number: ");
                num1 = scanner.nextDouble();
                System.out.println("Enter your second number: ");
                num2 = scanner.nextDouble();
                
                total = num1 * num2;
                System.out.println("Total = " + total);
                
                break;
                
            default:
                
                System.out.println("Invalid input. Enter 1-4.");
        }
        
        scanner.close();
    }
}
