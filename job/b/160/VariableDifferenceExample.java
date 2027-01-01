public class VariableDifferenceExample {
    // Field variable
    int fieldVar;

    public void method() {
        // Local variable
        int localVar = 10;
        System.out.println("Local variable: " + localVar);
    }

    public static void main(String[] args) {
        VariableDifferenceExample example = new VariableDifferenceExample();
        example.method();
        System.out.println("Field variable: " + example.fieldVar);
        // System.out.println(example.localVar); // This would cause a compilation error
    }
}
