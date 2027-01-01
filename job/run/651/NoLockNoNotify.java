public class NoLockNoNotify {
    public static void main(String[] args) {
        Object lock = new Object();
        try {
            lock.notify();
        } catch (IllegalMonitorStateException e) {
            System.out.println("without the lock: " + e);
        }
        synchronized (lock) {
            lock.notify();
            System.out.println("with the lock: fine");
        }
    }
}
