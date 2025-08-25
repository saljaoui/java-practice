import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class ParseDate {

    public static LocalDateTime parseIsoFormat(String stringDate) {
        return LocalDateTime.parse(stringDate);
    }

    public static LocalDate parseFullTextFormat(String stringDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE dd MMMM yyyy", Locale.FRENCH);
        LocalDate date = LocalDate.parse(stringDate, formatter);
        return date;
    }

    public static LocalTime parseTimeFormat(String stringDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH 'heures du soir,' mm 'minutes et' ss 'secondes'");
        return LocalTime.parse(stringDate, formatter).plusHours(12);
    }

}