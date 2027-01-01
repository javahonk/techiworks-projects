final class FinalClass {
    public void display() {
        System.out.println("This is a final class.");
    }
}

// This will cause a compilation error
// class SubClass extends FinalClass {
// }

public class Main {
    public static void main(String[] args) {
        FinalClass finalClass = new FinalClass();
        finalClass.display();
    }
}
