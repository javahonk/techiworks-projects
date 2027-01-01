class OverloadingReturnType {
    // Invalid overloading
    // public int display(int a) {
    //     return a;
    // }

    // public void display(int a) {
    //     System.out.println("Display with int: " + a);
    // }

    // Valid overloading
    public void display(int a) {
        System.out.println("Display with int: " + a);
    }

    public void display(String a) {
        System.out.println("Display with String: " + a);
    }
}

public class Main {
    public static void main(String[] args) {
        OverloadingReturnType obj = new OverloadingReturnType();
        obj.display(1); // Output: Display with int: 1
        obj.display("Hello"); // Output: Display with String: Hello
    }
}
