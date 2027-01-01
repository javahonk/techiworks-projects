import java.io.*;
import java.net.*;

class NetworkSerializationExample {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(1234);
             Socket clientSocket = new Socket("localhost", 1234)) {
             
            // Server side
            new Thread(() -> {
                try (Socket socket = serverSocket.accept();
                     ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream())) {
                    Person person = new Person("Bob", 25);
                    out.writeObject(person);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }).start();

            // Client side
            try (ObjectInputStream in = new ObjectInputStream(clientSocket.getInputStream())) {
                Person receivedPerson = (Person) in.readObject();
                System.out.println("Received Person: " + receivedPerson);
            } catch (IOException | ClassNotFoundException e) {
                e.printStackTrace();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

class Person implements Serializable {
    private final String name;
    private final int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return name + ", " + age;
    }
}
