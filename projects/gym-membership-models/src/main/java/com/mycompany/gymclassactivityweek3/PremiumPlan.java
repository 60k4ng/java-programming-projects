/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gymclassactivityweek3;

/**
 *
 * @author User
 */
public class PremiumPlan extends StandardPlan {
    private String gym;
    private String name;
    private String surname;
    private int idNum;
   private String sportsCourt1hr; 
   private String groupActivities;
   
   //constructor
   public PremiumPlan(String gym, String name, String surname, int idNum, String sportsCourt1hr, String groupActivities){
       super(gym, name, surname, idNum); //calls the constructor of the superclass
       this.sportsCourt1hr = sportsCourt1hr;
       this.groupActivities = groupActivities;
   }
   
   //getter
   public String getSportsCourt1hr(){
       return sportsCourt1hr;
   }
   
   //setter
   public void setSportsCourt1hr(String sportsCourt1hr){
       this.sportsCourt1hr = sportsCourt1hr;
   }
}
