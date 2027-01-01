public class WaitNotifySyncExample {
    private final Object lock = new Object();

    public void doWait() {
        synchronized (lock) {
            try {
                System.out.println("Waiting...");
                lock.wait();
                System.out.println("Resumed");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void doNotify() {
        synchronized (lock) {
            System.out.println("Notifying...");
            lock.notify();
        }
    }

    public static void main(String[] args) {
        WaitNotifySyncExample example = new WaitNotifySyncExample();

        Thread t1 = new Thread(example::doWait);
        Thread t2 = new Thread(example::doNotify);

        t1.start();
        try {
            Thread.sleep(1000); // Ensure t1 starts and waits
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        t2.start();
    }
}
