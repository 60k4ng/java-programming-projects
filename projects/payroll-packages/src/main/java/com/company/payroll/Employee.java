/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.company.payroll;

/**
 *
 * @author User
 */
public class Employee {
    private String name;
    private double hourlyRate;
    
    //constructor
    public Employee(String name, double hourlyRate){
        this.name = name;
        this.hourlyRate = hourlyRate;
    }
    
    //getter
    public String getName(){
        return name;
    }
    
    public double getHourlyRate(){
        return hourlyRate;
    }
}
