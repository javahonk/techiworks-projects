import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class LockTypes {
    public static void main(String[] args) throws InterruptedException {
        ReentrantLock lock = new ReentrantLock();
        var book = new ReentrantReadWriteLock();
        Thread other = new Thread(() -> {
            try {
                if (lock.tryLock(100, TimeUnit.MILLISECONDS)) lock.unlock();
                else System.out.println("ReentrantLock: gave up after 100 ms");
            } catch (InterruptedException e) { return; }
            System.out.println("second reader gets in: " + book.readLock().tryLock());
            System.out.println("writer gets in: " + book.writeLock().tryLock());
        });
        lock.lock();
        book.readLock().lock();
        try {
            other.start();
            other.join();
        } finally {
            book.readLock().unlock();
            lock.unlock();
        }
    }
}
