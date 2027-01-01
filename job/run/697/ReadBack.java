import java.io.*;

public class ReadBack {
    static class Person implements Serializable {
        private static final long serialVersionUID = 1L;
        final String name;
        Person(String name) { this.name = name; System.out.println("constructor"); }
    }

    public static void main(String[] args) throws Exception {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        new ObjectOutputStream(bytes).writeObject(new Person("Ann"));
        System.out.println(bytes.size() + " bytes written");
        try (ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray()))) {
            Person back = (Person) in.readObject();
            System.out.println("read: " + back.name);
        }
    }
}
