interface Swimmer {
    default String swim() { return "swims"; }
}

interface Flyer {
    default String fly() { return "flies"; }
}

public class Duck implements Swimmer, Flyer {
    public static void main(String[] args) {
        Duck duck = new Duck();
        System.out.println("The duck " + duck.swim() + " and " + duck.fly());
    }
}
