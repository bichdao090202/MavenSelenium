package railwayy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import railway.Constant;

public class TicketPriceDetailPage extends GeneralPage {

    private By lblHeader = By.xpath("//h1[text()='Ticket Price']");
    private String sBookTicket = "//td[text()='%s']/following-sibling::td/a[text()='Book ticket']";
    
    private By bookTicketLinkBySeat(String seatType) {
        return By.xpath(String.format(sBookTicket, seatType));
    }

    public boolean isTicketPricePageDisplayed() {
        return Constant.WEBDRIVER.findElement(lblHeader).isDisplayed();
    }

    public BookTicketPage clickBookTicket(String seatType) {
        WebElement link = Constant.WEBDRIVER.findElement(bookTicketLinkBySeat(seatType));
        link.click();
        return new BookTicketPage();
    }
}
