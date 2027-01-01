final class UtilityClass {
    public static void printMessage(String message) {
        System.out.println(message);
    }
}

// This would cause a compilation error
// public class SubClass extends UtilityClass {
// }

public class Main {
    public static void main(String[] args) {
        UtilityClass.printMessage("Hello, World!");
    }
}
