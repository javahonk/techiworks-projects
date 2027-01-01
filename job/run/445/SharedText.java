public class SharedText {
    static String text = "";
    static synchronized void addSafely() { text += "x"; }

    static int run(Runnable work) throws InterruptedException {
        text = "";
        Runnable many = () -> { for (int i = 0; i < 5000; i++) work.run(); };
        Thread a = new Thread(many), b = new Thread(many);
        a.start(); b.start(); a.join(); b.join();
        return text.length();
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("without a lock, letters lost: " + (run(() -> text += "x") < 10000));
        System.out.println("with a lock: " + run(SharedText::addSafely));
    }
}
