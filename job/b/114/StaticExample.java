public class StaticExample {
    // Static variable
    static int staticVar = 10;

    // Static method
    public static void staticMethod() {
        System.out.println("Static method called. staticVar = " + staticVar);
    }

    // Static block
    static {
        System.out.println("Static block executed. staticVar = " + staticVar);
    }

    public static void main(String[] args) {
        // Accessing static variable and method without creating an instance
        System.out.println("Static variable: " + StaticExample.staticVar);
        StaticExample.staticMethod();
    }
}
