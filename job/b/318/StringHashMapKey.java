import java.util.HashMap;

public class StringHashMapKey {
    public static void main(String[] args) {
        HashMap<String, String> map = new HashMap<>();
        map.put("key", "value");

        System.out.println("Value: " + map.get("key"));
    }
}
