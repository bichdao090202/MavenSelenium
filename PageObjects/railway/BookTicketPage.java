package railway;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;

import common.DateTimeUtils;
import common.ElementUtils;
import common.WaitUtils;

public class BookTicketPage extends GeneralPage {

	private final By ddlDepartDate = By.name("Date");
	private final By ddlDepartStation = By.name("DepartStation");
	private final By ddlArriveStation = By.name("ArriveStation");
	private final By ddlSeatType = By.name("SeatType");
	private final By ddlTicketAmount = By.name("TicketAmount");
	private final By btnSubmitBookTicket = By.xpath("//input[@value='Book ticket']");

	public void selectDepartDate(LocalDate departDate) {
		selectDepartDate(departDate, Constant.DATE_FORMAT);
	}

	public void selectDepartDate(LocalDate departDate, String pattern) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
		String stringDate = departDate.format(formatter);
		ElementUtils.selectByVisibleText(ddlDepartDate, stringDate);
	}

	public void setTicketAmount(int amount) {
		ElementUtils.selectByVisibleText(ddlTicketAmount, amount + "");
	}

	public void clickSubmitBookTicket() {
		ElementUtils.clickElement(btnSubmitBookTicket);
	}

	public LocalDate getDepartDate() {
		String sDepartDate = ElementUtils.getSelectedText(ddlDepartDate);
		return DateTimeUtils.parseToLocalDate(sDepartDate, Constant.DATE_FORMAT);
	}

	public BookingResultPage bookTicket(Ticket ticket) {
		ElementUtils.scrollToElement(btnSubmitBookTicket);
		RailwayStation currentDepartStaion = getDepartStaion();
		selectDepartDate(ticket.getDepartDate());
		ElementUtils.selectByVisibleText(ddlDepartStation, ticket.getDepartStation().getValue());
		if (!currentDepartStaion.equals(ticket.getDepartStation()))
			WaitUtils.waitUntilStale(ddlArriveStation);
		ElementUtils.selectByVisibleText(ddlArriveStation, ticket.getArrivalStation().getValue());
		ElementUtils.selectByVisibleText(ddlSeatType, ticket.getSeatType().getValue());
		ElementUtils.selectByVisibleText(ddlTicketAmount, ticket.getTicketAmount() + "");
		clickSubmitBookTicket();
		return new BookingResultPage();
	}

//	public String getDepartStaionText() {
//		ElementUtils.scrollToElement(ddlDepartStation);
//		return ElementUtils.getSelectedText(ddlDepartStation);
//	}
//
//	public String getArriveStationText() {
//		ElementUtils.scrollToElement(ddlArriveStation);
//		return ElementUtils.getSelectedText(ddlArriveStation);
//	}
	
	public RailwayStation getDepartStaion() {
		ElementUtils.scrollToElement(ddlDepartStation);
		String departStaionText = ElementUtils.getSelectedText(ddlDepartStation);
		return RailwayStation.fromValue(departStaionText);
	}

	public RailwayStation getArriveStation() {
		ElementUtils.scrollToElement(ddlArriveStation);
		String arriveStation = ElementUtils.getSelectedText(ddlArriveStation);
		return RailwayStation.fromValue(arriveStation);
	}
	
	public SeatType getCurrentSeatType() {
		String currentSeatTypeText = ElementUtils.getSelectedText(ddlSeatType);
		return SeatType.fromValue(currentSeatTypeText);
	}

}