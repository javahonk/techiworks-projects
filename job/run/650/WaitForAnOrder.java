import java.util.ArrayList;
import java.util.List;

public class WaitForAnOrder {
    public static void main(String[] args) throws InterruptedException {
        List<String> orders = new ArrayList<>();
        Thread shop = new Thread(() -> {
            synchronized (orders) {
                try {
                    while (orders.isEmpty()) {
                        System.out.println("shop: no order, I wait");
                        orders.wait();
                    }
                } catch (InterruptedException e) { return; }
                System.out.println("shop: got " + orders.removeFirst());
            }
        });
        shop.start();
        Thread.sleep(300);
        synchronized (orders) {
            orders.add("one bell");
            orders.notifyAll();
        }
    }
}
