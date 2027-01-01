import java.util.concurrent.atomic.LongAdder;

public class LongAdderExample {
    public static void main(String[] args) {
        LongAdder counter = new LongAdder();
        counter.increment();
        counter.increment();
        System.out.println("Counter value: " + counter.sum());
    }
}
