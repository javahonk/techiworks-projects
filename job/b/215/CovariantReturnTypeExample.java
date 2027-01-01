class Animal {
    Animal getAnimal() {
        return this;
    }
}

class Dog extends Animal {
    @Override
    Dog getAnimal() {
        return this;
    }
}

public class CovariantReturnTypeExample {
    public static void main(String[] args) {
        Dog dog = new Dog();
        Animal animal = dog.getAnimal();
        System.out.println(animal.getClass().getName()); // Output: Dog
    }
}
