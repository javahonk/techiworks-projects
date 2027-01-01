import java.lang.management.ManagementFactory;

public class WhichCollector {
    public static void main(String[] args) {
        ManagementFactory.getGarbageCollectorMXBeans()
                .forEach(gc -> System.out.println(gc.getName()));
    }
}
