package Common;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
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
     * @param daysToAdd
     * @param pattern example: "M/d/yyyy", "dd/MM/yyyy", "yyyy-MM-dd", "EEEE, dd MMMM yyyy",...
     * @return return LocalDate
     */
    public static LocalDate getNextDate(int daysToAdd) {
        LocalDate resultDate = LocalDate.now().plusDays(daysToAdd);
        return resultDate;
    }
    
    
    

}
