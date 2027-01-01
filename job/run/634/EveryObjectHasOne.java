public class EveryObjectHasOne {
    public static void main(String[] args) throws InterruptedException {
        int[] seats = new int[3];                  // an array as a lock
        Thread other = new Thread(() -> {
            synchronized (seats) { System.out.println("other thread: now it is my turn"); }
        });
        synchronized (seats) {
            other.start();
            Thread.sleep(200);
            System.out.println("other thread: " + other.getState());
        }
        other.join();

        try {
            synchronized (EveryObjectHasOne.class) { throw new IllegalStateException(); }
        } catch (IllegalStateException e) {
            System.out.println("still locked after the exception: "
                    + Thread.holdsLock(EveryObjectHasOne.class));
        }
    }
}
