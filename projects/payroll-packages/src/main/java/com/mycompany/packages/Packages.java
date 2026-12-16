/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.packages;
import java.time.LocalTime; 
import java.time.format.DateTimeFormatter;
import java.time.Duration;
/**
 *
 * @author User
 */
public class Packages {

    public static void main(String[] args) {
        LocalTime time = LocalTime.now(); //method of the LocalTime class. Gives us the current time
         DateTimeFormatter newTime = DateTimeFormatter.ofPattern("HH:mm:s");
        LocalTime clockOut = LocalTime.of(17, 0);
        Duration workingHours = Duration.between(time, clockOut);
       
        double hours = workingHours.toHours();
        double rate = hours * 50;
        
        System.out.println("The duration is " + workingHours);
        System.out.println("The duration is " + rate);
        System.out.println("The duration is " + newTime);
    }
}
