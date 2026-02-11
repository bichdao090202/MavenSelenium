package railway;

import java.util.List;

import loader.RoutePriceLoader;
import reader.DataReader;
import reader.ExcelDataReader;

public class filereader {

	public static void main(String[] args) throws Exception {
		DataReader reader = new ExcelDataReader();
		List<RoutePrice> routePrices = RoutePriceLoader.load(reader, "TestData.xlsx", "Testcase14");
		System.out.println(routePrices);
	}
}
