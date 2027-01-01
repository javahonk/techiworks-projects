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
        this(10); // Calls Child(int num)
        System.out.println("Child constructor");
    }

    Child(int num) {
        super(num); // Calls Parent(int num)
        System.out.println("Child constructor with parameter: " + num);
    }
}

public class Main {
    public static void main(String[] args) {
        Child child1 = new Child();
        // Output:
        // Parent constructor with parameter: 10
        // Child constructor with parameter: 10
        // Child constructor

        Child child2 = new Child(20);
        // Output:
        // Parent constructor with parameter: 20
        // Child constructor with parameter: 20
    }
}
