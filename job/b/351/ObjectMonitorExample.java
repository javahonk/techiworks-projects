public class ObjectMonitorExample {
    private final Object lock = new Object();

    public void waitForSignal() {
        synchronized (lock) {
            try {
                System.out.println("Waiting for signal...");
                lock.wait();
                System.out.println("Received signal!");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void sendSignal() {
        synchronized (lock) {
            System.out.println("Sending signal...");
            lock.notify();
        }
    }

    public static void main(String[] args) {
        ObjectMonitorExample example = new ObjectMonitorExample();

        Thread t1 = new Thread(example::waitForSignal);
        Thread t2 = new Thread(example::sendSignal);

        t1.start();
        try {
            Thread.sleep(1000); // Ensure t1 starts and waits
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        t2.start();
    }
}
