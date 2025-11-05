 
package a2;
class Vehicle { 
    public void drive() { 
        System.out.println("Repairing a vehicle");
    }
} 
class Car extends Vehicle { 
    @Override 
    public void drive() { 
        System.out.println("Repairing a car");
    }
} 
public class A2 { 
    public static void main(String[] args) { 
        Vehicle vehicle = new Vehicle();
 
        Car car = new Car();
        
        vehicle.drive();  
      
        car.drive();  
    }
} 
