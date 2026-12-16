/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.emailprogram;
import java.util.Scanner;
/**
 *
 * @author User
 */
public class EmailProgram {

    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in);
        
        //declare variables
        String email;
        String username;
        String domain;
        
        //prompts
        
        System.out.println("Enter your email address: ");
        email = scanner.nextLine();
        
        if(email.contains("@")){
            System.out.println("EMAIL: " + email) ;
            
            
            username = email.substring(0, email.indexOf("@")); 
            //extracts everything up to @ sign from the user's input
            domain = email.substring(email.indexOf("@") + 1);
            //extracts everything after the @ sign from the user's input
            
            
            System.out.println("USERNAME: " + username); //output created username
            System.out.println("DOMAIN: " + domain); //output created domain
            
        }
        else{
            System.out.println("ERROR: Email must contain an '@'");
        }
        
        
        scanner.close();
    }
}
