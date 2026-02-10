package entity;

import Enums.SeatCode;

public class TicketPrice {
    private SeatCode seatCode;
    private int price;

    public TicketPrice(SeatCode seatCode, int price) {
        this.seatCode = seatCode;
        this.price = price;
    }

    public SeatCode getSeatCode() {
        return seatCode;
    }

    public int getPrice() {
        return price;
    }

	@Override
	public String toString() {
		return "TicketPrice [seatCode=" + seatCode + ", price=" + price + "]";
	}
    
    
}

