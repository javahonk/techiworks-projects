import java.util.HashMap;

public class NoEqualsHashCode {
    private int id;
    private String name;

    public NoEqualsHashCode(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public static void main(String[] args) {
        HashMap<NoEqualsHashCode, String> map = new HashMap<>();
        NoEqualsHashCode obj1 = new NoEqualsHashCode(1, "John");
        NoEqualsHashCode obj2 = new NoEqualsHashCode(1, "John");

        map.put(obj1, "First Entry");
        System.out.println(map.get(obj2)); // null
    }
}
