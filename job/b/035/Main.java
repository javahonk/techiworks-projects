abstract class Animal {
    abstract void makeSound();

    void eat() {
        System.out.println("This animal eats food.");
    }
}

class Dog extends Animal {
    void makeSound() {
        System.out.println("Woof Woof");
    }
}

public class Main {
    public static void main(String[] args) {
        // Animal animal = new Animal(); // This will cause a compilation error

        Dog dog = new Dog();
        dog.makeSound(); // Output: Woof Woof
        dog.eat(); // Output: This animal eats food.
    }
}
