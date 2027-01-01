public class ThreadCommunicationExample {
    private final Object lock = new Object();
    private boolean isReady = false;

    public void waitMethod() {
        synchronized (lock) {
            while (!isReady) {
                try {
                    System.out.println("Waiting...");
                    lock.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("Notified and proceeding");
        }
    }

    public void notifyMethod() {
        synchronized (lock) {
            isReady = true;
            System.out.println("Notifying...");
            lock.notify();
        }
    }

    public static void main(String[] args) {
        ThreadCommunicationExample example = new ThreadCommunicationExample();

        Thread t1 = new Thread(example::waitMethod);
        Thread t2 = new Thread(example::notifyMethod);

        t1.start();
        try {
            Thread.sleep(1000); // Ensure t1 starts and waits
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        t2.start();
    }
}
