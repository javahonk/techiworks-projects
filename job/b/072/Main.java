class Calculator {
    // Overloaded method for adding two integers
    int add(int a, int b) {
        return a + b;
    }

    // Overloaded method for adding two doubles
    double add(double a, double b) {
        return a + b;
    }

    // Overloaded method for adding three integers
    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println(calc.add(5, 3));        // Output: 8
        System.out.println(calc.add(2.5, 3.5));    // Output: 6.0
        System.out.println(calc.add(1, 2, 3));     // Output: 6
    }
}
