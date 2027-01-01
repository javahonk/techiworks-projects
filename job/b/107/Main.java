class Animal {
    // Static method (static binding)
    static void staticMethod() {
        System.out.println("Animal static method");
    }

    // Instance method (dynamic binding)
    void instanceMethod() {
        System.out.println("Animal instance method");
    }
}

class Dog extends Animal {
    // Static method (static binding)
    static void staticMethod() {
        System.out.println("Dog static method");
    }

    // Instance method (dynamic binding)
    @Override
    void instanceMethod() {
        System.out.println("Dog instance method");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal animal = new Dog();
        animal.staticMethod(); // Static binding, calls Animal's staticMethod
        animal.instanceMethod(); // Dynamic binding, calls Dog's instanceMethod
    }
}
