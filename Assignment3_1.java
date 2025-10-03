// Abstract class
abstract class Vehicle {
    String brand;
    int speed;

    // Constructor
    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    // Abstract method
    abstract void start();

    // Concrete method
    void displayInfo() {
        System.out.println("Brand: " + brand + ", Speed: " + speed + " km/h");
    }
}
// Interface
interface FuelEfficient {
    double calculateMileage();
}
// Car class inheriting Vehicle and implementing FuelEfficient
class Car extends Vehicle implements FuelEfficient {
    double fuelConsumed;  // liters
    double distance;      // kilometers

    Car(String brand, int speed, double distance, double fuelConsumed) {
        super(brand, speed);
        this.distance = distance;
        this.fuelConsumed = fuelConsumed;
    }

    
    void start() {
        System.out.println(brand + " Car is starting...");
    }

    
    public double calculateMileage() {
        return distance / fuelConsumed;
    }
}
// Bike class inheriting Vehicle and implementing FuelEfficient
class Bike extends Vehicle implements FuelEfficient {
    double fuelConsumed;
    double distance;

    Bike(String brand, int speed, double distance, double fuelConsumed) {
        super(brand, speed);
        this.distance = distance;
        this.fuelConsumed = fuelConsumed;
    }

    
    void start() {
        System.out.println(brand + " Bike is starting...");
    }

    
    public double calculateMileage() {
        return distance / fuelConsumed;
    }
}
public class Assignment3_1 {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 120, 500, 25);
        Bike bike = new Bike("Honda", 80, 300, 10);

        // Car
        car.start();
        car.displayInfo();
        System.out.println("Car Mileage: " + car.calculateMileage() + " km/l\n");

        // Bike
        bike.start();
        bike.displayInfo();
        System.out.println("Bike Mileage: " + bike.calculateMileage() + " km/l");
    }
}
