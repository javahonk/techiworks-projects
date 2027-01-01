// Superclass
class Animal {
    public void eat() {
        System.out.println("Eating...");
    }
}

// Subclass
class Dog extends Animal {
    public void bark() {
        System.out.println("Barking...");
    }
}

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat(); // Inherited method
        dog.bark(); // Subclass-specific method
    }
}
