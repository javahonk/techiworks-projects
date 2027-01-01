import java.lang.management.ManagementFactory;

public class JvmMemory {
    public static void main(String[] args) {
        Integer a = 127, b = 127, c = 128, d = 128;
        System.out.println("127 from the cache: " + (a == b));
        System.out.println("128 from the cache: " + (c == d));
        for (var pool : ManagementFactory.getMemoryPoolMXBeans()) {
            System.out.println(pool.getType() + ": " + pool.getName());
        }
    }
}
