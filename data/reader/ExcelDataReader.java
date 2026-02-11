package reader;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import common.ExcelUtils;

public class ExcelDataReader implements DataReader {

	@Override
	public List<Map<String, String>> read(String filePath, String sheetName) {

		List<Map<String, String>> rows = new ArrayList<>();

		try (FileInputStream fis = new FileInputStream(filePath); Workbook workbook = WorkbookFactory.create(fis)) {

			Sheet sheet = workbook.getSheet(sheetName);

			if (sheet == null) {
				throw new RuntimeException("Sheet not found: " + sheetName);
			}

			Row headerRow = sheet.getRow(0);

			List<String> headers = new ArrayList<>();

			for (int col = 0; col < headerRow.getLastCellNum(); col++) {
				String header = ExcelUtils.getCellString(headerRow.getCell(col)).trim().toLowerCase();
				headers.add(header);
			}

			for (int i = 1; i <= sheet.getLastRowNum(); i++) {

				Row row = sheet.getRow(i);
				if (row == null)
					continue;

				Map<String, String> rowData = new HashMap<>();

				boolean isEmptyRow = true;

				for (int col = 0; col < headers.size(); col++) {

					String value = ExcelUtils.getCellString(row.getCell(col));

					if (!value.isBlank()) {
						isEmptyRow = false;
					}

					rowData.put(headers.get(col), value);
				}

				if (!isEmptyRow) {
					rows.add(rowData);
				}
			}

		} catch (Exception e) {
			throw new RuntimeException("Error reading Excel: " + filePath, e);
		}

		return rows;
	}
}