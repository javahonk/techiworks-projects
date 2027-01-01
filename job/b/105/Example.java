public class Example {
    // Static field
    static int staticVar = 10;

    // Static method
    public static void staticMethod() {
        System.out.println("Static method called. staticVar = " + staticVar);
    }

    public static void main(String[] args) {
        // Accessing static field and method using class name
        System.out.println("Static variable: " + Example.staticVar);
        Example.staticMethod();
    }
}
