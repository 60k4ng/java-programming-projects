/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.dicerollingprogram;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author User
 */
public class DiceRollingProgram {

    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       Random random = new Random();
       //declare variables
       int diceAmount;
       int total = 0;
       //user prompts
       System.out.println("HOW MANY DICE WOULD YOU LIKE TO ROLL?");
       diceAmount = scanner.nextInt();
       
       if(diceAmount > 0){
           
           // for loop for each dice iteration
           for(int i = 0; i < diceAmount; i++){
               
               int roll = random.nextInt(1, 7);
               
               printDie(roll);
               
               System.out.println("You rolled a " + roll); //each iteration will give user a random number between 1 and 6
               
               total += roll; // adds up the roll amount from each iteration
           }
           //print total
           System.out.println("TOTAL: " + total);
       }
       
       else{
           System.out.println("INVALID AMOUNT");
       }
       
       
       
       scanner.close();
    }
//ASCII method
    static void printDie(int roll){
        
        String dice1 = """
                      --------
                     |        |
                     |   0    |
                     |        |
                      --------
                     """;
                   
        String dice2 = """
                      --------
                     |  0     |
                     |        |
                     |      0 |
                      --------
                     """;
                     
        String dice3 = """
                      --------
                     | 0      |
                     |   0    |
                     |     0  |
                      --------
                     """;
                     
        String dice4 = """
                      --------
                     | 0    0 |
                     |        |
                     | 0    0 |
                      --------
                     """;
                     
        String dice5;
        dice5 = """
                 --------
                | 0    0 |
                |   0    |
                | 0    0 |
                 --------
                """;
                     
        String dice6 = """
                      --------
                     | 0    0 |
                     | 0    0 |
                     | 0    0 |
                      --------
                     """;
                     
                     switch(roll){
                         case 1 -> System.out.print(dice1);
                         case 2 -> System.out.print(dice2);
                         case 3 -> System.out.print(dice3);
                         case 4 -> System.out.print(dice4);
                         case 5 -> System.out.print(dice5);
                         case 6 -> System.out.print(dice6);
                         default -> System.out.print("INVALID ROLL");
                         
                     }
    }
}
