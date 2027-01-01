class Parent {
    public void display(int a) {
        System.out.println("Parent display with int: " + a);
    }

    public void display(String a) {
        System.out.println("Parent display with String: " + a);
    }
}

class Child extends Parent {
    @Override
    public void display(int a) {
        System.out.println("Child display with int: " + a);
    }

    public void display(int a, int b) {
        System.out.println("Child display with two ints: " + a + ", " + b);
    }
}

public class Main {
    public static void main(String[] args) {
        Child child = new Child();
        child.display(1); // Output: Child display with int: 1
        child.display("Hello"); // Output: Parent display with String: Hello
        child.display(1, 2); // Output: Child display with two ints: 1, 2
    }
}
