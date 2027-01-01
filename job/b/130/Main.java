// Class definition (encapsulation)
class Car {
    private String brand;
    private int speed;

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void accelerate() {
        speed += 10;
    }
}

// Inheritance
class SportsCar extends Car {
    private boolean turbo;

    public boolean isTurbo() {
        return turbo;
    }

    public void setTurbo(boolean turbo) {
        this.turbo = turbo;
    }

    @Override
    public void accelerate() {
        setSpeed(getSpeed() + 20);
    }
}

// Polymorphism
interface Animal {
    void makeSound();
}

class Dog implements Animal {
    @Override
    public void makeSound() {
        System.out.println("Bark");
    }
}

class Cat implements Animal {
    @Override
    public void makeSound() {
        System.out.println("Meow");
    }
}

public class Main {
    public static void main(String[] args) {
        // Encapsulation example
        Car car = new Car();
        car.setBrand("Toyota");
        car.setSpeed(100);
        System.out.println("Brand: " + car.getBrand() + ", Speed: " + car.getSpeed());

        // Inheritance example
        SportsCar sportsCar = new SportsCar();
        sportsCar.setBrand("Ferrari");
        sportsCar.setSpeed(200);
        sportsCar.setTurbo(true);
        System.out.println("Brand: " + sportsCar.getBrand() + ", Speed: " + sportsCar.getSpeed() + ", Turbo: " + sportsCar.isTurbo());

        // Polymorphism example
        Animal myDog = new Dog();
        Animal myCat = new Cat();
        myDog.makeSound(); // Output: Bark
        myCat.makeSound(); // Output: Meow
    }
}
