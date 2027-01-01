class Parent {
    void display() {
        System.out.println("Parent display");
    }
}

class Child extends Parent {
    @Override
    void display() {
        System.out.println("Child display");
    }
}

public class VirtualFunctionExample {
    public static void main(String[] args) {
        Parent obj = new Child();
        obj.display(); // Output: Child display
    }
}
