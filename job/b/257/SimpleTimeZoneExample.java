import java.util.Calendar;
import java.util.SimpleTimeZone;
import java.util.TimeZone;

public class SimpleTimeZoneExample {
    public static void main(String[] args) {
        // Create a SimpleTimeZone object with a raw offset of -5 hours from GMT
        int rawOffset = -5 * 60 * 60 * 1000; // -5 hours in milliseconds
        SimpleTimeZone timeZone = new SimpleTimeZone(rawOffset, "EST");
        
        // Set the start and end rules for daylight saving time
        timeZone.setStartRule(Calendar.MARCH, 2, Calendar.SUNDAY, 2 * 60 * 60 * 1000); // 2nd Sunday of March at 2:00 AM
        timeZone.setEndRule(Calendar.NOVEMBER, 1, Calendar.SUNDAY, 2 * 60 * 60 * 1000); // 1st Sunday of November at 2:00 AM
        
        // Print the raw offset and the ID of the time zone
        System.out.println("Time Zone ID: " + timeZone.getID());
        System.out.println("Raw Offset (in hours): " + (timeZone.getRawOffset() / (60 * 60 * 1000)));
    }
}
