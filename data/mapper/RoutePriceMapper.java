package mapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import railway.RailwayStation;
import railway.RoutePrice;
import railway.SeatType;
import railway.TicketPrice;

public class RoutePriceMapper {

	public static RoutePrice map(Map<String, String> rowData) {

		RailwayStation depart = RailwayStation.fromValue(rowData.getOrDefault("depart", ""));

		RailwayStation arrival = RailwayStation.fromValue(rowData.getOrDefault("arrival", ""));

		List<TicketPrice> prices = new ArrayList<>();

		for (SeatType seat : SeatType.values()) {

			String priceStr = rowData.getOrDefault(seat.getCode().toLowerCase(), "");

			if (!priceStr.isBlank()) {
				prices.add(new TicketPrice(seat, Integer.parseInt(priceStr)));
			}
		}

		return new RoutePrice(depart, arrival, prices);
	}
}