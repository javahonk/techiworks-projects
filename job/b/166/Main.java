class Parent {
    int num = 10;

    void display() {
        System.out.println("Parent display method");
    }
}

class Child extends Parent {
    int num = 20;

    void display() {
        super.display(); // Calls Parent's display method
        System.out.println("Child display method");
    }

    void show() {
        System.out.println("Parent num: " + super.num); // Accesses Parent's num
        System.out.println("Child num: " + num);
    }
}

public class Main {
    public static void main(String[] args) {
        Child child = new Child();
        child.display(); // Output: Parent display method, Child display method
        child.show(); // Output: Parent num: 10, Child num: 20
    }
}
