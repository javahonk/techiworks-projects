// Superclass
class Animal {
    String name;

    void eat() {
        System.out.println(name + " is eating.");
    }
}

// Subclass
class Cat extends Animal {
    void meow() {
        System.out.println(name + " is meowing.");
    }
}

public class Main {
    public static void main(String[] args) {
        Cat cat = new Cat();
        cat.name = "Whiskers";  // Inherited field
        cat.eat();              // Inherited method
        cat.meow();             // Subclass-specific method
    }
}
