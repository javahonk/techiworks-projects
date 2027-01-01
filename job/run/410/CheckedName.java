public class CheckedName {
    public static void main(String[] args) {
        StringBuilder name = new StringBuilder("report.txt");
        boolean allowed = name.toString().endsWith(".txt");
        name.replace(0, name.length(), "passwords.db");   // after the check
        System.out.println("allowed: " + allowed + ", opened: " + name);

        String fixed = "report.txt";
        fixed.replace("report.txt", "passwords.db");      // changes nothing
        System.out.println("still: " + fixed);
    }
}
