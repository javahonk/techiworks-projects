import java.lang.reflect.Modifier;

public class FourLevels {
    public int a;
    protected int b;
    int c;
    private int d;

    public static void main(String[] args) {
        for (var field : FourLevels.class.getDeclaredFields()) {
            String word = Modifier.toString(field.getModifiers());
            System.out.println(field.getName() + ": " + (word.isEmpty() ? "no word, so package only" : word));
        }
    }
}
