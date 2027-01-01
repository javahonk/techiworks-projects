public class Example {
    // final variable
    final int CONSTANT = 10;

    // final method
    public final void display() {
        System.out.println("This is a final method.");
    }

    // final class
    public final class FinalClass {
    }

    // finally block
    public void doSomething() {
        try {
            System.out.println("Try block");
        } finally {
            System.out.println("Finally block executed");
        }
    }

    // finalize method
    @Override
    protected void finalize() throws Throwable {
        System.out.println("Finalize method called");
    }

    public static void main(String[] args) {
        Example example = new Example();
        example.doSomething();
    }
}
