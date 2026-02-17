package commonn;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;

public class ExcelUtils {
	private static final DataFormatter formatter = new DataFormatter();
	
	public static String getCellString(Cell cell) {
        if (cell == null) return "";
        return formatter.formatCellValue(cell).trim();
    }

    public static int getCellInt(Cell cell) {
        if (cell == null) return 0;

        String value = formatter.formatCellValue(cell).trim();
        if (value.isEmpty()) return 0;

        return Integer.parseInt(value);
    }

}
