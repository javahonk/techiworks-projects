public class StaticRestrictions {
    static int staticVar = 10;
    int instanceVar = 20;

    static void staticMethod() {
        System.out.println("Static variable: " + staticVar);
        // Cannot access instanceVar directly
        // System.out.println("Instance variable: " + instanceVar); // Error
    }

    public static void main(String[] args) {
        staticMethod();
    }
}
