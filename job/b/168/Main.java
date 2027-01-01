class Parent {
    Parent() {
        System.out.println("Parent constructor");
    }

    Parent(int num) {
        System.out.println("Parent constructor with parameter: " + num);
    }
}

class Child extends Parent {
    Child() {
        // Invalid: Cannot use both this() and super() in the same constructor
        // this(10);
        // super();
        System.out.println("Child constructor");
    }

    Child(int num) {
        super(num); // Valid
        System.out.println("Child constructor with parameter: " + num);
    }
}

public class Main {
    public static void main(String[] args) {
        Child child1 = new Child(); // Output: Parent constructor, Child constructor
        Child child2 = new Child(20); // Output: Parent constructor with parameter: 20, Child constructor with parameter: 20
    }
}
