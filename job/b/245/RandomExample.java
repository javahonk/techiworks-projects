import java.util.random.RandomGenerator;

public class RandomExample {
    public static void main(String[] args) {
        RandomGenerator random = RandomGenerator.of("L128X128MixRandom");
        System.out.println(random.nextInt());
    }
}
