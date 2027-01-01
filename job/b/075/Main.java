abstract class Animal {
    abstract void makeSound();
}

class Lion extends Animal {
    void makeSound() {
        System.out.println("Lion roars");
    }
}

class Elephant extends Animal {
    void makeSound() {
        System.out.println("Elephant trumpets");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal animal1 = new Lion();
        Animal animal2 = new Elephant();
        animal1.makeSound(); // Output: Lion roars
        animal2.makeSound(); // Output: Elephant trumpets
    }
}
