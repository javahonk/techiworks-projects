// File: Main.java
class MyClass {
    public void display() {
        System.out.println("This is MyClass.");
    }
}

class AnotherClass {
    public void show() {
        System.out.println("This is AnotherClass.");
    }
}

public class Main {
    public static void main(String[] args) {
        MyClass myClass = new MyClass();
        AnotherClass anotherClass = new AnotherClass();
        myClass.display();
        anotherClass.show();
    }
}
