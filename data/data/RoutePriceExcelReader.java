package data;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import Common.EnumUtils;
import Common.ExcelUtils;
import Enums.RailwayStation;
import Enums.SeatCode;
import entity.RoutePrice;
import entity.TicketPrice;

public class RoutePriceExcelReader {

	public static List<RoutePrice> read(String filePath) throws IOException {
		List<RoutePrice> routePrices = new ArrayList<>();

		FileInputStream fis = new FileInputStream(filePath);
		Workbook workbook = new XSSFWorkbook(fis);
		Sheet sheet = workbook.getSheet("Testcase14");

		if (sheet == null) {
			throw new RuntimeException("Sheet 'Testcase14' not found");
		}

		Row headerRow = sheet.getRow(0);

		for (int i = 1; i <= sheet.getLastRowNum(); i++) {
			Row row = sheet.getRow(i);
			if (row == null)
				continue;

			try {
				String departRaw = ExcelUtils.getCellString(row.getCell(0));
				String arrivalRaw = ExcelUtils.getCellString(row.getCell(1));

				// 👉 Bỏ qua row trống
				if (departRaw.isEmpty() && arrivalRaw.isEmpty()) {
					continue;
				}

				RailwayStation depart = EnumUtils.toStation(departRaw);
				RailwayStation arrival = EnumUtils.toStation(arrivalRaw);

				List<TicketPrice> prices = new ArrayList<>();

				for (int col = 2; col < headerRow.getLastCellNum(); col++) {
					String seatCodeStr = ExcelUtils.getCellString(headerRow.getCell(col));
					int price = ExcelUtils.getCellInt(row.getCell(col));

					SeatCode seatCode = SeatCode.valueOf(seatCodeStr);
					prices.add(new TicketPrice(seatCode, price));
				}

				routePrices.add(new RoutePrice(depart, arrival, prices));
				System.out.println(routePrices);

			} catch (Exception e) {
				throw new RuntimeException(
						"Error at Excel row " + (i + 1) + " | depart='" + ExcelUtils.getCellString(row.getCell(0)) + "'"
								+ " | arrival='" + ExcelUtils.getCellString(row.getCell(1)) + "'",
						e);
			}
		}

		workbook.close();
		fis.close();

		return routePrices;
	}

}
