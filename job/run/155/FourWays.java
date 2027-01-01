import java.io.*;

public class FourWays {
    static class Bike implements Cloneable, Serializable {
        Bike() { System.out.println("  constructor runs"); }
        Bike copy() throws CloneNotSupportedException { return (Bike) clone(); }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("new");
        Bike bike = new Bike();
        System.out.println("reflection");
        Bike.class.getDeclaredConstructor().newInstance();
        System.out.println("clone");
        bike.copy();
        System.out.println("readObject");
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        new ObjectOutputStream(bytes).writeObject(bike);
        Object back = new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray())).readObject();
        System.out.println("a new object: " + (back != bike));
    }
}
