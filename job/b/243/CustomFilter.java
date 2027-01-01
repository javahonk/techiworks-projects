import java.io.*;
import java.util.*;

public class CustomFilter {
    public static void main(String[] args) throws Exception {
        ObjectInputFilter.Config.setSerialFilter(info -> {
            if (info.serialClass() != null) {
                return info.serialClass() == ArrayList.class ? ObjectInputFilter.Status.ALLOWED : ObjectInputFilter.Status.REJECTED;
            }
            return ObjectInputFilter.Status.UNDECIDED;
        });

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(new ArrayList<>(List.of("one", "two", "three")));
        oos.close();

        ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
        ObjectInputStream ois = new ObjectInputStream(bais);
        ArrayList<String> list = (ArrayList<String>) ois.readObject();
        System.out.println(list);
    }
}
