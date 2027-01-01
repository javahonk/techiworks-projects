public class BackAgain {
    static BackAgain saved;

    @Override
    protected void finalize() {
        saved = this; // the object can be reached again
    }

    public static void main(String[] args) throws InterruptedException {
        new BackAgain(); // nothing refers to it
        System.gc();
        Thread.sleep(500);
        System.out.println("After the first time: " + (saved != null));
        saved = null;
        System.gc();
        Thread.sleep(500);
        System.out.println("After the second time: " + (saved != null));
    }
}
