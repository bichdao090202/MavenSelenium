package common;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateTimeUtils {

	/**
	 * Parses a date string to LocalDate using the given pattern.
	 * 
	 * @param dateString the date string (e.g. "12/02/2026")
	 * @param pattern    the date pattern (e.g. "dd/MM/yyyy")
	 * @return parsed LocalDate
	 * @throws DateTimeParseException if the text cannot be parsed
	 */
	public static LocalDate parseToLocalDate(String dateString, String pattern) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
		return LocalDate.parse(dateString, formatter);
	}

}
