public class Example {
    // Static variable
    static int staticCounter = 0;

    // Non-static variable
    int instanceCounter = 0;

    public Example() {
        staticCounter++;
        instanceCounter++;
    }

    public static void main(String[] args) {
        Example obj1 = new Example();
        Example obj2 = new Example();
        System.out.println("Static Counter: " + Example.staticCounter); // Output: 2
        System.out.println("Instance Counter (obj1): " + obj1.instanceCounter); // Output: 1
        System.out.println("Instance Counter (obj2): " + obj2.instanceCounter); // Output: 1
    }
}
