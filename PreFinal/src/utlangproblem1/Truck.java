/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utlangproblem1;

/**
 *
 * @author User
 */
public class Truck extends Vehicle {
    private int max_load;
    
    public Truck(int max_load, String brand, String model) {
        super(brand, model);
        this.max_load = max_load;
    }
    
    public int getMax_load(){
        return max_load;
    }

    public void setMax_load(int max_load){
        this.max_load = max_load;
    }

    @Override
    public String toString() {
        return "Truck{" + "max_load=" + max_load + '}';
    }

    
}
