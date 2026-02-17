package commonn;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;

public class DateTimeUtils {
	private static final String DATE_FORMAT = "M/d/yyyy";
    private static final DateFormat dateFormat = new SimpleDateFormat(DATE_FORMAT);

    public static String getFormattedDate() {
        LocalDateTime localDateTime = LocalDateTime.now().plusDays(8);
        Date datePlus = Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
        return dateFormat.format(datePlus);
    }
    
    /**
     * Parses a date string to LocalDate using the given pattern.
     * @param dateString the date string (e.g. "12/02/2026")
     * @param pattern the date pattern (e.g. "dd/MM/yyyy")
     * @return parsed LocalDate
     * @throws DateTimeParseException if the text cannot be parsed
     */
    public static LocalDate parseToLocalDate(String dateString, String pattern) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        return LocalDate.parse(dateString, formatter);
    }
    
}
