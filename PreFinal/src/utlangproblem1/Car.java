/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utlangproblem1;

/**
 *
 * @author User
 */
public class Car extends Vehicle {
private int num_doors; 

    public Car(int num_doors, String brand, String model) {
        super(brand, model);
        this.num_doors = num_doors;
    }
    
    public int getNum_doors(){
        return num_doors;
    }
    
    public void setNum_doors(int num_doors){
        this.num_doors = num_doors;
    }

    @Override
    public String toString() {
        return "Car{" + "num_doors=" + num_doors + '}';
    }
   
    
}
