package railway;

import java.util.Objects;

public class TicketPrice {
    private SeatType seatType;
    private int price;

    public TicketPrice(SeatType seatType, int price) {
        this.seatType = seatType;
        this.price = price;
    }
    
    public String getSeatType() {
        return seatType.getCode();
    }

    public int getPrice() {
        return price;
    }

	@Override
	public String toString() {
		return "TicketPrice [seatType=" + seatType.getValue() + ", price=" + price + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(price, seatType);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		TicketPrice other = (TicketPrice) obj;
		return price == other.price && seatType == other.seatType;
	}
	
	
    
    
}

