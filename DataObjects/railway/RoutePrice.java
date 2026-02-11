package railway;

import java.util.List;

import railway.RailwayStation;

public class RoutePrice {

	private RailwayStation departStation;
	private RailwayStation arriveStation;
	private List<TicketPrice> prices;
	
	public RoutePrice() {
		super();
	}
	
	public RoutePrice(RailwayStation departStation, RailwayStation arriveStation, List<TicketPrice> prices) {
		super();
		this.departStation = departStation;
		this.arriveStation = arriveStation;
		this.prices = prices;
	}

	public RailwayStation getDepart() {
		return departStation;
	}

	public void setDepart(RailwayStation departStation) {
		this.departStation = departStation;
	}

	public RailwayStation getArrive() {
		return arriveStation;
	}

	public void setArrive(RailwayStation arriveStation) {
		this.arriveStation = arriveStation;
	}

	public List<TicketPrice> getPrices() {
		return prices;
	}

	public void setPrices(List<TicketPrice> prices) {
		this.prices = prices;
	}

	@Override
	public String toString() {
		return "RoutePrice [departStation=" + departStation.getValue() + ", arriveStation=" + arriveStation.getValue() + ", prices=" + prices
				+ "]";
	}
	
	
	
}
