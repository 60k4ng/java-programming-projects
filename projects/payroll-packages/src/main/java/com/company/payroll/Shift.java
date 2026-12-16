/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.payroll;

/**
 *
 * @author User
 */

import java.time.LocalDateTime;
import java.time.Duration;


public class Shift {
    private LocalDateTime clockIn;
    private LocalDateTime clockOut;
    
    //clock in method
    public void clockIn(){
        clockIn  = LocalDateTime.now();
    }
    
    //clock out method
    public void clockOut(){
        clockOut = LocalDateTime.now();
    }
    
    //calculate hours worked
    public double getHoursWorked(){
        Duration duration = Duration.between(clockIn, clockOut);
        return duration.toMinutes() / 60.0;
    }
}
