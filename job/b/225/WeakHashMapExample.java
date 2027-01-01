import java.util.WeakHashMap;

public class WeakHashMapExample {
    public static void main(String[] args) {
        WeakHashMap<MyClass, String> weakMap = new WeakHashMap<>();
        MyClass key = new MyClass();
        weakMap.put(key, "Value");

        System.out.println("Before GC: " + weakMap.get(key));
        key = null; // Remove strong reference to key
        System.gc();
        System.out.println("After GC: " + weakMap.size());
    }
}

class MyClass {
    @Override
    public String toString() {
        return "MyClass instance";
    }
}
