// Final class
final class FinalClass {
    // Final variable
    public final int value = 10;

    // Final method
    public final void display() {
        System.out.println("Final class and method");
    }
}

// This would cause a compilation error
// public class SubClass extends FinalClass {
// }

public class Main {
    public static void main(String[] args) {
        FinalClass obj = new FinalClass();
        System.out.println("Final variable: " + obj.value);
        obj.display();
    }
}
