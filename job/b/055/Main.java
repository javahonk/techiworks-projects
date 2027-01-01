interface Animal {
    void eat();
}

interface Bird extends Animal {
    void fly();
}

class Sparrow implements Bird {
    public void eat() {
        System.out.println("Sparrow is eating");
    }

    public void fly() {
        System.out.println("Sparrow is flying");
    }
}

public class Main {
    public static void main(String[] args) {
        Sparrow sparrow = new Sparrow();
        sparrow.eat(); // Output: Sparrow is eating
        sparrow.fly(); // Output: Sparrow is flying
    }
}
