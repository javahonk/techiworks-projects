public class OuterClass {
    int instanceVar = 10;
    static int staticVar = 20;

    // Non-static inner class
    class InnerClass {
        void display() {
            System.out.println("Instance variable: " + instanceVar);
            System.out.println("Static variable: " + staticVar);
        }
    }

    // Static nested class
    static class StaticNestedClass {
        void display() {
            // Cannot access instanceVar directly
            // System.out.println("Instance variable: " + instanceVar); // Error
            System.out.println("Static variable: " + staticVar);
        }
    }

    public static void main(String[] args) {
        // Instantiating non-static inner class
        OuterClass outer = new OuterClass();
        OuterClass.InnerClass inner = outer.new InnerClass();
        inner.display();

        // Instantiating static nested class
        OuterClass.StaticNestedClass nested = new OuterClass.StaticNestedClass();
        nested.display();
    }
}
