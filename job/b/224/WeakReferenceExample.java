import java.lang.ref.WeakReference;

public class WeakReferenceExample {
    public static void main(String[] args) {
        MyClass obj = new MyClass();
        WeakReference<MyClass> weakRef = new WeakReference<>(obj);
        obj = null; // Remove strong reference to obj

        System.out.println("Before GC: " + weakRef.get());
        System.gc();
        System.out.println("After GC: " + weakRef.get());
    }
}

class MyClass {
    @Override
    public String toString() {
        return "MyClass instance";
    }
}
