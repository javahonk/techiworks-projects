import java.io.*;

class MyClass implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private transient int age;

    public MyClass(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "MyClass{name='" + name + "', age=" + age + '}';
    }
}

public class TransientExample {
    public static void main(String[] args) {
        MyClass obj = new MyClass("Alice", 30);
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("data.obj"));
             ObjectInputStream in = new ObjectInputStream(new FileInputStream("data.obj"))) {
            out.writeObject(obj);
            MyClass newObj = (MyClass) in.readObject();
            System.out.println(newObj);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
