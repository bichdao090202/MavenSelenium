package loader;

import java.util.List;

import mapper.RoutePriceMapper;
import railway.RoutePrice;
import reader.DataReader;

public class RoutePriceLoader {

	public static List<RoutePrice> load(DataReader reader, String filePath, String sheetName) {
		return reader.read(filePath, sheetName).stream().map(RoutePriceMapper::map).toList();
	}
}
