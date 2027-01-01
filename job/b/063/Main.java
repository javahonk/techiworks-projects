interface TestInterface {
    void abstractMethod(); // implicitly public and abstract

    default void defaultMethod() {
        System.out.println("Default method");
    }

    static void staticMethod() {
        System.out.println("Static method");
    }

    private void privateMethod() {
        System.out.println("Private method");
    }
}

class TestClass implements TestInterface {
    public void abstractMethod() {
        System.out.println("Abstract method implemented");
    }
}

public class Main {
    public static void main(String[] args) {
        TestClass obj = new TestClass();
        obj.abstractMethod(); // Output: Abstract method implemented
        obj.defaultMethod(); // Output: Default method

        TestInterface.staticMethod(); // Output: Static method
    }
}
