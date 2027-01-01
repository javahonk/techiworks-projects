class Parent {
    public void display() {
        System.out.println("Parent display method");
    }
}

class Child extends Parent {
    @Override
    public void display() throws RuntimeException { // Unchecked exception allowed
        System.out.println("Child display method");
        throw new RuntimeException("Unchecked exception");
    }
}

public class ExceptionInOverrideExample {
    public static void main(String[] args) {
        Parent p = new Child();
        p.display();
    }
}
