public class Example {
    // Invalid overloading
    // public int method(int a) {
    //     return a;
    // }

    // public double method(int a) {
    //     return a;
    // }

    // Valid overloading
    public int method(int a, int b) {
        return a + b;
    }

    public double method(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        Example example = new Example();
        System.out.println("Int method: " + example.method(1, 2));
        System.out.println("Double method: " + example.method(1.0, 2.0));
    }
}
