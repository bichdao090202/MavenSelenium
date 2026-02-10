package Railway;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

import Common.ElementUtils;
import Common.WaitUtils;
import Constant.Constant;
import Enums.RailwayStation;
import Enums.SeatType;
import entity.Ticket;

public class BookTicketPage extends GeneralPage {

    private final By ddlDepartDate = By.name("Date");
    private final By ddlDepartStation = By.name("DepartStation");
    private final By ddlArriveStation = By.xpath("//*[@name='ArriveStation']");
    private final By ddlSeatType = By.name("SeatType");
    private final By ddlTicketAmount = By.name("TicketAmount");
    private final By btnSubmitBookTicket = By.xpath("//input[@value='Book ticket']");

    public BookTicketPage selectDepartDateByIndex(int index) {
        new Select(Constant.WEBDRIVER.findElement(ddlDepartDate)).selectByIndex(index);
        return this;
    }

    public BookTicketPage selectTicketAmount(String amount) {
        new Select(Constant.WEBDRIVER.findElement(ddlTicketAmount)).selectByVisibleText(amount);
        return this;
    }

    public BookingResultPage submitBooking() {
        Constant.WEBDRIVER.findElement(btnSubmitBookTicket).click();
        return new BookingResultPage();
    }
    
    /**
     * Select date with default format from constant
     * @param daysFromToday
     */
    public void selectDepartDate (LocalDate departDate) {
    	selectDepartDate(departDate, Constant.DATE_FORMAT);
    }
    
    public void selectDepartDate (LocalDate departDate, String pattern) {
    	DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
    	String stringDate = departDate.format(formatter);
        ElementUtils.selectByVisibleText(ddlDepartDate, stringDate);
    }
    
    public void setDepartStation(RailwayStation railwayStation) {
    	ElementUtils.selectByVisibleText(ddlDepartStation, railwayStation.getValue());
    }
    
    public void setArriveStation(RailwayStation railwayStation) {
    	ElementUtils.selectByVisibleText(ddlArriveStation, railwayStation.getValue());
    }
    
    public void setSeatType(SeatType seatType) {
    	ElementUtils.selectByVisibleText(ddlSeatType, seatType.getValue());
    }
    
    public void setTicketAmount(int amount) {
    	ElementUtils.selectByVisibleText(ddlTicketAmount, amount+"");
    }
    
    public void clickSubmitBookTicket() {
    	ElementUtils.clickElement(btnSubmitBookTicket);
    }
    
    public BookingResultPage setTicket(Ticket ticket) {
    	ElementUtils.scrollToElement(btnSubmitBookTicket);
    	selectDepartDate(ticket.getDepartDate());
    	setDepartStation(ticket.getDepartStation());
    	WaitUtils.waitUntilStale(ddlArriveStation);
    	setArriveStation(ticket.getArrivalStation());
    	setSeatType(ticket.getSeatType());
    	setTicketAmount(ticket.getTicketAmount());
    	clickSubmitBookTicket();
    	return new BookingResultPage();
    }
    
    public boolean checkTicketStation(RailwayStation departStaion, RailwayStation arriveStation) {
    	ElementUtils.scrollToElement(ddlArriveStation);
    	String actualDepartStaion = ElementUtils.getSelectedText(ddlDepartStation);
//    	System.out.println(actualDepartStaion);
    	String actualArriveStationStaion = ElementUtils.getSelectedText(ddlArriveStation);
    	if (!actualDepartStaion.equals(departStaion.getValue()))
    		return false;
    	if (!actualArriveStationStaion.equals(arriveStation.getValue()))
    		return false;
    	return true;
    }
    

}