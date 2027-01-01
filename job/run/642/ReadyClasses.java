import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class ReadyClasses {
    public static void main(String[] args) throws InterruptedException {
        AtomicInteger visitors = new AtomicInteger();
        Map<String, Integer> sold = new ConcurrentHashMap<>();
        Runnable work = () -> {
            for (int i = 0; i < 100_000; i++) {
                visitors.incrementAndGet();
                sold.merge("bell", 1, Integer::sum);
            }
        };
        Thread a = new Thread(work), b = new Thread(work);
        a.start(); b.start();
        a.join(); b.join();
        System.out.println(visitors + " visitors, " + sold.get("bell") + " bells");
    }
}
