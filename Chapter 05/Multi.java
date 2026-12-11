// Parent class
class Vehicle {
    void start() {
        System.out.println("Vehicle is starting...");
    }
}

// Intermediate class (inherits from Vehicle)
class Car extends Vehicle {
    void drive() {
        System.out.println("Car is driving...");
    }
}

// Child class (inherits from Car)
class ElectricCar extends Car {
    void charge() {
        System.out.println("Electric car is charging...");
    }
}

// Main class to run the program
public class Multi {
    public static void main(String[] args) {
        ElectricCar ec = new ElectricCar();
        ec.start();   // Inherited from Vehicle
        ec.drive();   // Inherited from Car
        ec.charge();  // Defined in ElectricCar
    }
}