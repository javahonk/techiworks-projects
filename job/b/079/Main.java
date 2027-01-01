// Superclass
class Vehicle {
    String brand;
    int year;

    void start() {
        System.out.println("Vehicle started");
    }
}

// Subclass
class Car extends Vehicle {
    int numDoors;

    void honk() {
        System.out.println("Car is honking");
    }
}

public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        car.brand = "Toyota";
        car.year = 2020;
        car.numDoors = 4;

        car.start(); // Inherited method
        car.honk();  // Subclass-specific method

        System.out.println(car.brand + " " + car.year + " with " + car.numDoors + " doors");
        // Output: Toyota 2020 with 4 doors
    }
}
