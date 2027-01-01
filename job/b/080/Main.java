class A {
    void methodA() {
        System.out.println("Method A");
    }
}

class B {
    void methodB() {
        System.out.println("Method B");
    }
}

// The following code will cause a compilation error
// class C extends A, B {
// }

class C extends A {
    void methodC() {
        System.out.println("Method C");
    }
}

public class Main {
    public static void main(String[] args) {
        C obj = new C();
        obj.methodA(); // Output: Method A
        obj.methodC(); // Output: Method C
    }
}
