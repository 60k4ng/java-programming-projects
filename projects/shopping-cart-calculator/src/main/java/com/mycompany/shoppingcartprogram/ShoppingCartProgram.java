/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.shoppingcartprogram;
import java.util.Scanner;
/**
 *
 * @author User
 */
public class ShoppingCartProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // declare variables
        double amount;
        String itemName;
        int quantity;
        
        //prompts
        System.out.print("Enter an order item: ");
        itemName = scanner.nextLine();
        
        System.out.print("Enter item amount: R");
        amount = scanner.nextInt();
        
        System.out.print("How many are you purchasing? (enter quantity) ");
        quantity = scanner.nextInt();
        
        double orderTotal = amount * quantity;
        
        
        //DISPLAY
        System.out.print("\nYou ordered " + quantity + " " + itemName + "/s. ");
        System.out.print("\nYour total is: R" + orderTotal);
        
        scanner.close();
    }
}
