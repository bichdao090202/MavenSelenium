package railway;

import railway.SeatType;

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
}

