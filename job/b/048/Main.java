class OuterClass {
    public interface InnerInterface {
        void innerMethod();
    }
}

class ImplementingClass implements OuterClass.InnerInterface {
    public void innerMethod() {
        System.out.println("Inner interface method implemented");
    }
}

public class Main {
    public static void main(String[] args) {
        OuterClass.InnerInterface obj = new ImplementingClass();
        obj.innerMethod(); // Output: Inner interface method implemented
    }
}
