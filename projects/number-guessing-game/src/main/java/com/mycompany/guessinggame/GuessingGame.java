/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.guessinggame;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author User
 */
public class GuessingGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        //declare variables
        int userChoice;
        int randomNum = random.nextInt(1, 101); //from 1 - 101. the last number is excluded
        int attempts = 0;
        
        System.out.println("I'm thinking of a number from 1 to 101");
        System.out.print("Guess the number:");
        userChoice = scanner.nextInt();
        
        do{
            if(userChoice > randomNum)
        {
                System.out.println("Too high");
                System.out.print("Guess again:");
                userChoice = scanner.nextInt();
        }
        else if(userChoice < randomNum){
            System.out.println("Too low.");
            System.out.print("Guess again:");
            userChoice = scanner.nextInt();
        }
            attempts++;
        }while(userChoice != randomNum);
        
        System.out.println("Correct! The correct number was " + randomNum);
        System.out.println("Total attempts: " + attempts);
        
        scanner.close();
    }
}
