public class VariableTypesExample {
    // Class variable
    static int classVar = 10;

    // Member variable
    int memberVar = 20;

    public void method() {
        // Local variable
        int localVar = 30;
        System.out.println("Local variable: " + localVar);
    }

    public static void main(String[] args) {
        VariableTypesExample example = new VariableTypesExample();
        example.method();
        System.out.println("Member variable: " + example.memberVar);
        System.out.println("Class variable: " + classVar);
    }
}
