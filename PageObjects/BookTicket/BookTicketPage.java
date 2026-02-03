package BookTicket;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

import Constant.Constant;
import Railway.GeneralPage;

public class BookTicketPage extends GeneralPage {

    private By ddlDepartDate = By.name("Date");
    private By ddlSeatType = By.name("SeatType");
    private By ddlTicketAmount = By.name("TicketAmount");
    private By btnBookTicket = By.xpath("//input[@value='Book ticket']");

    public BookTicketPage selectDepartDateByIndex(int index) {
        new Select(Constant.WEBDRIVER.findElement(ddlDepartDate)).selectByIndex(index);
        return this;
    }

    public BookTicketPage selectTicketAmount(String amount) {
        new Select(Constant.WEBDRIVER.findElement(ddlTicketAmount)).selectByVisibleText(amount);
        return this;
    }

    public BookingResultPage submitBooking() {
        Constant.WEBDRIVER.findElement(btnBookTicket).click();
        return new BookingResultPage();
    }
}