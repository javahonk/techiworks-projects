interface A {
    void methodA();
}

interface B {
    void methodB();
}

interface C extends A, B {
    void methodC();
}

class ImplementingClass implements C {
    public void methodA() {
        System.out.println("Method A");
    }

    public void methodB() {
        System.out.println("Method B");
    }

    public void methodC() {
        System.out.println("Method C");
    }
}

public class Main {
    public static void main(String[] args) {
        ImplementingClass obj = new ImplementingClass();
        obj.methodA(); // Output: Method A
        obj.methodB(); // Output: Method B
        obj.methodC(); // Output: Method C
    }
}
