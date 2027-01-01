class Parent {
    public final void display() {
        System.out.println("Parent display method");
    }
}

class Child extends Parent {
    // This would cause a compilation error
    // @Override
    // public void display() {
    //     System.out.println("Child display method");
    // }
}

public class Main {
    public static void main(String[] args) {
        Child child = new Child();
        child.display(); // Output: Parent display method
    }
}
