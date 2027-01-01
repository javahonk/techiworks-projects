class Parent {
    int value = 10;
}

class Child extends Parent {
    int value = 20;
}

public class Main {
    public static void main(String[] args) {
        Parent p = new Child();
        System.out.println(p.value); // Output: 10
    }
}
