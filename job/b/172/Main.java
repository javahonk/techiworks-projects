class Parent {
    Parent() {
        this(10); // Calls parameterized constructor
        System.out.println("Parent constructor");
    }

    Parent(int num) {
        System.out.println("Parent constructor with parameter: " + num);
    }
}

class Child extends Parent {
    Child() {
        this(20); // Calls parameterized constructor of Child
        System.out.println("Child constructor");
    }

    Child(int num) {
        super(num); // Calls parameterized constructor of Parent
        System.out.println("Child constructor with parameter: " + num);
    }
}

public class Main {
    public static void main(String[] args) {
        Child child1 = new Child();
        // Output:
        // Parent constructor with parameter: 10
        // Parent constructor
        // Parent constructor with parameter: 20
        // Child constructor with parameter: 20
        // Child constructor

        Child child2 = new Child(30);
        // Output:
        // Parent constructor with parameter: 30
        // Child constructor with parameter: 30
    }
}
