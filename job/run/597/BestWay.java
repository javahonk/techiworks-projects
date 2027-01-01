import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class BestWay {
    public static void main(String[] args) throws Exception {
        try (var pool = Executors.newFixedThreadPool(2)) {      // for work that calculates
            Future<Integer> sum = pool.submit(() -> 40 + 2);
            System.out.println("result: " + sum.get());
        }
        try (var pool = Executors.newVirtualThreadPerTaskExecutor()) {   // for work that waits
            Future<Boolean> task = pool.submit(() -> Thread.currentThread().isVirtual());
            System.out.println("virtual: " + task.get());
        }
    }
}
