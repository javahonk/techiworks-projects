class OverloadingRestrictions {
    // Valid overloading
    public void display(int a) {
        System.out.println("Display with int: " + a);
    }

    public void display(String a) {
        System.out.println("Display with String: " + a);
    }

    public void display(int a, int b) {
        System.out.println("Display with two ints: " + a + ", " + b);
    }

    // Invalid overloading
    // public int display(int a) {
    //     return a;
    // }
}

public class Main {
    public static void main(String[] args) {
        OverloadingRestrictions obj = new OverloadingRestrictions();
        obj.display(1); // Output: Display with int: 1
        obj.display("Hello"); // Output: Display with String: Hello
        obj.display(1, 2); // Output: Display with two ints: 1, 2
    }
}
