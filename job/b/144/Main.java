import java.io.IOException;

class Parent {
    public void display() {
        System.out.println("Parent display method");
    }

    protected void show() throws IOException {
        System.out.println("Parent show method");
    }
}

class Child extends Parent {
    @Override
    public void display() {
        System.out.println("Child display method");
    }

    @Override
    protected void show() throws IOException {
        System.out.println("Child show method");
    }

    // Invalid overriding due to different return type
    // @Override
    // public int display() {
    //     return 0;
    // }
}

public class Main {
    public static void main(String[] args) {
        Child child = new Child();
        child.display(); // Output: Child display method
        try {
            child.show(); // Output: Child show method
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
