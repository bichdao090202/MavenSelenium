package railway;

import common.DateTimeUtils;
import common.ElementUtils;
import common.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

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

    public void selectDepartDate(LocalDate departDate) {
        selectDepartDate(departDate, Constant.DATE_FORMAT);
    }

    public void selectDepartDate(LocalDate departDate, String pattern) {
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
        String currentDepartStaion = getDepartStaionText();
        selectDepartDate(ticket.getDepartDate());
        setDepartStation(ticket.getDepartStation());
        if (!currentDepartStaion.equals(ticket.getDepartStation().getValue()))
            WaitUtils.waitUntilStale(ddlArriveStation);
        setArriveStation(ticket.getArrivalStation());
        setSeatType(ticket.getSeatType());
        setTicketAmount(ticket.getTicketAmount());
        clickSubmitBookTicket();
        return new BookingResultPage();
    }

    public String getDepartStaionText() {
        ElementUtils.scrollToElement(ddlDepartStation);
        return ElementUtils.getSelectedText(ddlDepartStation);
    }

    public String getArriveStationText() {
        ElementUtils.scrollToElement(ddlArriveStation);
        return ElementUtils.getSelectedText(ddlArriveStation);
    }

}