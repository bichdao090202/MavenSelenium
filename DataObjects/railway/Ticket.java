package railway;

import java.time.LocalDate;
import java.util.Objects;

import railway.RailwayStation;
import railway.SeatType;

public class Ticket {
	private LocalDate departDate;
	private RailwayStation departStation;
	private RailwayStation arrivalStation;
	private SeatType seatType;
	private int ticketAmount;
	
	public Ticket() {
		super();
	}

	public Ticket(LocalDate departDate, RailwayStation departFrom, RailwayStation arriveAt, SeatType seatType,
			int ticketAmount) {
		super();
		this.departDate = departDate;
		this.departStation = departFrom;
		this.arrivalStation = arriveAt;
		this.seatType = seatType;
		this.ticketAmount = ticketAmount;
	}

	public LocalDate getDepartDate() {
		return departDate;
	}

	public void setDepartDate(LocalDate departDate) {
		this.departDate = departDate;
	}

	public RailwayStation getDepartStation() {
		return departStation;
	}

	public void setDepartStation(RailwayStation departStation) {
		this.departStation = departStation;
	}

	public RailwayStation getArrivalStation() {
		return arrivalStation;
	}

	public void setArrivalStation(RailwayStation arrivalStation) {
		this.arrivalStation = arrivalStation;
	}

	public SeatType getSeatType() {
		return seatType;
	}

	public void setSeatType(SeatType seatType) {
		this.seatType = seatType;
	}

	public int getTicketAmount() {
		return ticketAmount;
	}

	public void setTicketAmount(int ticketAmount) {
		this.ticketAmount = ticketAmount;
	}

	@Override
	public String toString() {
		return "Ticket [departDate=" + departDate + ", departStation=" + departStation + ", arrivalStation="
				+ arrivalStation + ", seatType=" + seatType + ", ticketAmount=" + ticketAmount + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(arrivalStation, departDate, departStation, seatType, ticketAmount);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Ticket other = (Ticket) obj;
		return arrivalStation == other.arrivalStation && Objects.equals(departDate, other.departDate)
				&& departStation == other.departStation && seatType == other.seatType
				&& ticketAmount == other.ticketAmount;
	}
	
	
	
	
	
	
	
	
	
	
}
