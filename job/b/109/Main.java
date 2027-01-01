interface MyInterface {
    static void staticMethod() {
        System.out.println("Static method in interface");
    }
}

public class Main {
    public static void main(String[] args) {
        MyInterface.staticMethod();
    }
}
