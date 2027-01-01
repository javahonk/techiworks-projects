// Superclass
class Animal {
    public void makeSound() {
        System.out.println("Animal sound");
    }
}

// Subclass
class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Bark");
    }
}

// Subclass
class Cat extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Meow");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal myAnimal = new Dog();
        myAnimal.makeSound(); // Output: Bark

        myAnimal = new Cat();
        myAnimal.makeSound(); // Output: Meow
    }
}
