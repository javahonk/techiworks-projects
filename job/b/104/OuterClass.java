public class OuterClass {
    int instanceVar = 10;
    static int staticVar = 20;

    // Static inner class
    static class StaticInnerClass {
        void display() {
            // Can access static members of the outer class
            System.out.println("Static variable: " + staticVar);
            // Cannot access non-static members directly
            // System.out.println("Instance variable: " + instanceVar); // Error
        }
    }

    // Non-static inner class
    class InnerClass {
        void display() {
            // Can access both static and non-static members of the outer class
            System.out.println("Instance variable: " + instanceVar);
            System.out.println("Static variable: " + staticVar);
        }
    }

    public static void main(String[] args) {
        // Instantiating the static inner class
        OuterClass.StaticInnerClass staticInner = new OuterClass.StaticInnerClass();
        staticInner.display();

        // Instantiating the non-static inner class
        OuterClass outer = new OuterClass();
        OuterClass.InnerClass inner = outer.new InnerClass();
        inner.display();
    }
}
