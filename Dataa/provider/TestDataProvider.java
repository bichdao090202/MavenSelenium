package provider;

import java.util.List;

import org.testng.annotations.DataProvider;

import loader.RoutePriceLoader;
import railway.RoutePrice;
import reader.DataReader;
import reader.ExcelDataReader;

public class TestDataProvider {
	
	@DataProvider(name = "routePriceData")
    public static Object[][] routePriceData() {
		DataReader reader = new ExcelDataReader();
		List<RoutePrice> routePrices = RoutePriceLoader.load(reader, "TestData.xlsx", "Testcase14");
        Object[][] data = new Object[routePrices.size()][1];
        for (int i = 0; i < routePrices.size(); i++) {
            data[i][0] = routePrices.get(i);
        }
        return data;
    }

}
