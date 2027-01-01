import java.io.*;

public class ExternalizableExample implements Externalizable {
    private String data;

    public ExternalizableExample() {
        // Default constructor
    }

    public ExternalizableExample(String data) {
        this.data = data;
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeUTF(data);
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        data = in.readUTF();
    }

    public String getData() {
        return data;
    }

    public static void main(String[] args) {
        try {
            ExternalizableExample example = new ExternalizableExample("Hello, Externalizable!");
            
            // Serialize the object
            FileOutputStream fos = new FileOutputStream("externalizable.dat");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            example.writeExternal(oos);
            oos.close();
            
            // Deserialize the object
            FileInputStream fis = new FileInputStream("externalizable.dat");
            ObjectInputStream ois = new ObjectInputStream(fis);
            ExternalizableExample newExample = new ExternalizableExample();
            newExample.readExternal(ois);
            ois.close();
            
            System.out.println("Deserialized Data: " + newExample.getData());
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
