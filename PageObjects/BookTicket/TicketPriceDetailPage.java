package BookTicket;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Constant.Constant;
import Railway.GeneralPage;

public class TicketPriceDetailPage extends GeneralPage {

    private By pageHeader = By.xpath("//h1[text()='Ticket Price']");

    private By bookTicketLinkBySeat(String seatType) {
        return By.xpath("//td[text()='" + seatType + "']/following-sibling::td/a[text()='Book ticket']");
    }

    public boolean isTicketPricePageDisplayed() {
        return Constant.WEBDRIVER.findElement(pageHeader).isDisplayed();
    }

    public BookTicketPage clickBookTicket(String seatType) {
        WebElement link = Constant.WEBDRIVER.findElement(bookTicketLinkBySeat(seatType));
        link.click();
        return new BookTicketPage();
    }
}
