class PolymorphismExample {
    public void display(int a) {
        System.out.println("Display with int: " + a);
    }

    public void display(String a) {
        System.out.println("Display with String: " + a);
    }
}

class Parent {
    public void show() {
        System.out.println("Parent show method");
    }
}

class Child extends Parent {
    @Override
    public void show() {
        System.out.println("Child show method");
    }
}

public class Main {
    public static void main(String[] args) {
        PolymorphismExample polymorphism = new PolymorphismExample();
        polymorphism.display(1); // Output: Display with int: 1
        polymorphism.display("Hello"); // Output: Display with String: Hello

        Parent parent = new Child();
        parent.show(); // Output: Child show method
    }
}
