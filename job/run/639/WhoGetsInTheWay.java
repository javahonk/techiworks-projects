public class WhoGetsInTheWay {
    private final Object lock = new Object();

    synchronized void method() { }

    void block() {
        synchronized (lock) { }
    }

    public static void main(String[] args) throws InterruptedException {
        WhoGetsInTheWay shop = new WhoGetsInTheWay();
        Thread a = new Thread(shop::method), b = new Thread(shop::block);
        synchronized (shop) {            // somebody outside locks the object
            a.start();
            b.start();
            Thread.sleep(300);
            System.out.println("method: " + a.getState());
            System.out.println("block:  " + b.getState());
        }
    }
}
