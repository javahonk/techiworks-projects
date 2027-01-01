public class Example {
    static int staticVar = 10;
    int instanceVar = 20;

    // Static method
    static void staticMethod() {
        System.out.println("Static method called. staticVar = " + staticVar);
    }

    // Instance method
    void instanceMethod() {
        System.out.println("Instance method called. instanceVar = " + instanceVar);
    }

    public static void main(String[] args) {
        Example.staticMethod(); // Calling static method
        Example example = new Example();
        example.instanceMethod(); // Calling instance method
    }
}
