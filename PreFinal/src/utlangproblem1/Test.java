/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utlangproblem1;

/**
 *
 * @author User
 */
public class Test {
    public static void main(String[] args){
        Engine e = new Engine(50000,"Diesel");
        e.setHorsepower(50000);
        System.out.println(e.getHorsepower());
        e.setFuel_type("Diesel");
        System.out.println(e.getFuel_type());
        
        Vehicle v = new Vehicle("Chevrolet", "V23");
        v.setBrand("Chevrolet");
        v.setModel("V23");
        v.setYear(2012);
        System.out.println(v.getBrand());
        System.out.println(v.getModel());
        System.out.println(v.getYear());
    }
    
}
