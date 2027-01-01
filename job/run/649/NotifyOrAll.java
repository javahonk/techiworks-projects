import java.util.concurrent.atomic.AtomicInteger;

public class NotifyOrAll {
    public static void main(String[] args) throws InterruptedException {
        Object lock = new Object();
        AtomicInteger awake = new AtomicInteger();
        for (int i = 0; i < 3; i++) {
            new Thread(() -> {
                synchronized (lock) {
                    try { lock.wait(); } catch (InterruptedException e) { return; }
                    awake.incrementAndGet();
                }
            }).start();
        }
        Thread.sleep(500);                     // now all three wait
        synchronized (lock) { lock.notify(); }
        Thread.sleep(500);
        System.out.println("after notify():    " + awake + " of 3 awake");
        synchronized (lock) { lock.notifyAll(); }
        Thread.sleep(500);
        System.out.println("after notifyAll(): " + awake + " of 3 awake");
    }
}
