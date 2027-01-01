import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

public class CountObjects {
    public static void main(String[] args) {
        Set<String> literals = Collections.newSetFromMap(new IdentityHashMap<>());
        Set<String> made = Collections.newSetFromMap(new IdentityHashMap<>());
        for (int i = 0; i < 1000; i++) {
            literals.add("bell");
            made.add(new String("bell"));
        }
        System.out.println("literal: " + literals.size() + " object");
        System.out.println("new:     " + made.size() + " objects");
    }
}
