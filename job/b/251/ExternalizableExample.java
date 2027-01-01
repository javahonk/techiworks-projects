import java.io.*;

class ExternalizablePerson implements Externalizable {
    private String name;
    private int age;

    public ExternalizablePerson() {
        // No-arg constructor required for Externalizable
    }

    public ExternalizablePerson(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeObject(name);
        out.writeInt(age);
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        name = (String) in.readObject();
        age = in.readInt();
    }

    @Override
    public String toString() {
        return "ExternalizablePerson{name='" + name + "', age=" + age + '}';
    }
}

public class ExternalizableExample {
    public static void main(String[] args) {
        ExternalizablePerson person = new ExternalizablePerson("Bob", 25);

        // Serialization
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("externalPerson.ser"))) {
            out.writeObject(person);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Deserialization
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("externalPerson.ser"))) {
            ExternalizablePerson deserializedPerson = (ExternalizablePerson) in.readObject();
            System.out.println("Deserialized ExternalizablePerson: " + deserializedPerson);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
