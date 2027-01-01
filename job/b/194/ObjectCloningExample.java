class MyObject implements Cloneable {
    int value;

    MyObject(int value) {
        this.value = value;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}

public class ObjectCloningExample {
    public static void main(String[] args) {
        try {
            MyObject original = new MyObject(10);
            MyObject clone = (MyObject) original.clone();
            System.out.println("Original value: " + original.value);
            System.out.println("Clone value: " + clone.value);
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
    }
}
