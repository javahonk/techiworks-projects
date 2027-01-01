import java.util.Calendar;
import java.util.GregorianCalendar;

public class GregorianCalendarExample {
    public static void main(String[] args) {
        // Create a GregorianCalendar instance with the current date and time
        GregorianCalendar calendar = new GregorianCalendar();
        
        // Get the current year, month, and day
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH); // Note: January is 0
        int day = calendar.get(Calendar.DAY_OF_MONTH);
        
        System.out.println("Current Date: " + (month + 1) + "/" + day + "/" + year);
        
        // Add 5 days to the current date
        calendar.add(Calendar.DAY_OF_MONTH, 5);
        int newDay = calendar.get(Calendar.DAY_OF_MONTH);
        int newMonth = calendar.get(Calendar.MONTH);
        int newYear = calendar.get(Calendar.YEAR);
        
        System.out.println("New Date after adding 5 days: " + (newMonth + 1) + "/" + newDay + "/" + newYear);
    }
}
