import java.time.ZonedDateTime;
import java.time.zone.ZoneRulesProvider;

public class Read {
    public static void main(String[] args) {
        System.out.println("Java " + Runtime.version() + " rules " + ZoneRulesProvider.getVersions("America/Vancouver").lastKey());
        System.out.println(ZonedDateTime.parse("2027-01-15T09:00:00-08:00[America/Vancouver]"));
    }
}
