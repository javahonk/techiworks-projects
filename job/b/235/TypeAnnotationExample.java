import java.lang.annotation.*;
import java.util.Arrays;
import java.util.List;

@Target(ElementType.TYPE_USE)
@interface NonNull {}

public class TypeAnnotationExample {
    public static void main(String[] args) {
        @NonNull List<String> list = Arrays.asList("A", "B", "C");
        list.forEach(System.out::println);
    }
}
