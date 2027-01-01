interface Runnable {
    void run();
}

class Task implements Runnable {
    public void run() {
        System.out.println("Task is running");
    }
}

public class Main {
    public static void main(String[] args) {
        Runnable task = new Task();
        task.run(); // Output: Task is running
    }
}
