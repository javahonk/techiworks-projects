public class StringSwitch {
    public static void main(String[] args) {
        String day = "Monday";
        switch (day) {
            case "Monday":
                System.out.println("Start of the work week");
                break;
            case "Friday":
                System.out.println("End of the work week");
                break;
            default:
                System.out.println("Midweek");
                break;
        }
    }
}
