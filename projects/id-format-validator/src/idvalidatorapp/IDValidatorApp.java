/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package idvalidatorapp;
import java.util.Scanner;
/**
 *
 * @author User
 */
public class IDValidatorApp {

    /**
     * @param args the command line arguments
     */

    public static void main(String[] args) 
    {

        try (Scanner scanner = new Scanner(System.in)) 
        {

            System.out.println("Enter your 13 digit ID:");
            String id = scanner.nextLine();

            try 
            {

                if (id.length() != 13) 
                {
                    System.out.println("Invalid ID: ID should have 13 digits.");
                    return;
                }

                Long.parseLong(id);

                System.out.println("Valid ID number.");
            } 
            catch (NumberFormatException e) 
            {
                System.out.println("Invalid ID: ID must contain numbers only.");
            }
        }
    }
}
