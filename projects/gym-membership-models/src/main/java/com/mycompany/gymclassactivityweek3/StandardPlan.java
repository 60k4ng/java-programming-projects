/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gymclassactivityweek3;

/**
 *
 * @author User
 */
public class StandardPlan {
    private String gym;
    private String name;
    private String surname;
    int idNum;
    
    //constructor
    public StandardPlan(String gym, String name, String surname, int idNum){
        this.gym = gym;
        this.name = name;
        this.surname = surname;
        this.idNum = idNum;
    }
    
    //getter
    public String getGym(){
        return gym;
    }
    public String getName(){
        return name;
    }
    public String getSurname(){
        return surname;
    }
    public int getIdNum(){
        return idNum;
    }
    //setter
    public void setGym(String gym){
        this.gym = gym;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setSurname(String surname){
        this.surname = surname;
    }
    public void setIdNum(int idNum){
        this.idNum = idNum;
    }
}

