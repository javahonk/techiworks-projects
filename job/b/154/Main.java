import java.io.*;

class TransientExample implements Serializable {
    private static final long serialVersionUID = 1L;
    String name;
    transient int age; // Transient variable

    public TransientExample(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

public class Main {
    public static void main(String[] args) {
        TransientExample example = new TransientExample("John", 30);

        // Serialize object
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("example.ser"))) {
            out.writeObject(example);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Deserialize object
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("example.ser"))) {
            TransientExample deserializedExample = (TransientExample) in.readObject();
            System.out.println("Name: " + deserializedExample.name + ", Age: " + deserializedExample.age); // Age will be 0
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
