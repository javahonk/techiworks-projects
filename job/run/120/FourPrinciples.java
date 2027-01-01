abstract class Animal {                       // abstraction: every animal has a sound
    private final String name;                // encapsulation: nobody outside changes it
    Animal(String name) { this.name = name; }
    abstract String sound();
    String talk() { return name + " says " + sound(); }
}

class Dog extends Animal {                    // inheritance: talk() comes for free
    Dog(String name) { super(name); }
    String sound() { return "woof"; }
}

class Cat extends Animal {
    Cat(String name) { super(name); }
    String sound() { return "meow"; }
}

public class FourPrinciples {
    public static void main(String[] args) {
        for (Animal animal : new Animal[] { new Dog("Rex"), new Cat("Tom") }) {
            System.out.println(animal.talk()); // polymorphism: one call, two answers
        }
    }
}
