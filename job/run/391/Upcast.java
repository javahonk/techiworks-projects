class Animal {
    void makeSound() { System.out.println("Animal sound"); }
}

class Dog extends Animal {
    @Override
    void makeSound() { System.out.println("Dog barks"); }
    void fetch() { System.out.println("Dog fetches"); }
}

public class Upcast {
    public static void main(String[] args) {
        Animal animal = new Dog();   // upcasting, no cast needed
        animal.makeSound();
        // animal.fetch();           does not compile: Animal has no fetch()
    }
}
