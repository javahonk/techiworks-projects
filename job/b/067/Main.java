abstract class Animal {
    abstract void makeSound();
}

class Lion extends Animal {
    void makeSound() {
        System.out.println("Lion roars");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal animal = new Lion();
        animal.makeSound(); // Output: Lion roars
    }
}
