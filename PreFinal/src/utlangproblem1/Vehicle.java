/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utlangproblem1;

/**
 *
 * @author User
 */
public class Vehicle {
    private String brand;
    private String model;
    private int year;
    
    public Vehicle(String brand, String model){
        this.brand = brand;
        this.model = model;    
    }
    
    public String getBrand(){  
        return brand;
    }  

    public void setBrand(String brand){ 
        this.brand = brand;
    }

    public String getModel(){
        return model;
    }
    
    public void setModel(String model){
        this.model = model;
    }
    
   public int getYear(){
       return year;
   }
    
   public void setYear(int year){
       this.year = year;
   }
   
   public void start_engine(){
    
   }
   }