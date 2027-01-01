import java.util.StringTokenizer;

public class StringVsStringTokenizer {
    public static void main(String[] args) {
        String str = "Java is fun";
        StringTokenizer st = new StringTokenizer(str, " ");
        while (st.hasMoreTokens()) {
            System.out.println(st.nextToken());
        }
    }
}
