import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class FormatDate {

    public static String formatToFullText(LocalDateTime dateTime) {
        if (dateTime == null) { return null; }
        DateTimeFormatter mounth = DateTimeFormatter.ofPattern("MMM", Locale.FRENCH);
        String mounthString = dateTime.format(mounth);
        
        return String.format("Le %d %s de l'an %d à %dh%dm et %ds", dateTime.getDayOfMonth(), mounthString, dateTime.getYear(), dateTime.getHour(), dateTime.getMinute(), dateTime.getSecond());
    }

    public static String formatSimple(LocalDate date) {
        if (date == null) { return null; }
        DateTimeFormatter mounth = DateTimeFormatter.ofPattern("MMMM", Locale.ITALIAN);
        String monthString = date.format(mounth);
        return String.format("%s %d %d", monthString, date.getDayOfMonth(), date.getYear() % 100);
    }

    public static String formatIso(LocalTime time) {
        if (time == null) { return null; }
        int nano = time.getNano();
        String secandString = String.format("%d:%d:%d", time.getHour(), time.getMinute(), time.getSecond());
        if (nano != 0) {
            secandString = secandString + ".00" + nano;
        }
        return secandString; 
    }
}