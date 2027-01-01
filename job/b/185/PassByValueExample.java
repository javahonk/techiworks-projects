public class PassByValueExample {
    public static void main(String[] args) {
        int a = 10;
        modifyPrimitive(a);
        System.out.println("Primitive after method call: " + a); // Output: 10

        MyObject obj = new MyObject();
        obj.value = 20;
        modifyObject(obj);
        System.out.println("Object value after method call: " + obj.value); // Output: 30
    }

    static void modifyPrimitive(int num) {
        num = 20;
    }

    static void modifyObject(MyObject obj) {
        obj.value = 30;
    }
}

class MyObject {
    int value;
}
