package railway;

import common.ElementUtils;
import org.openqa.selenium.By;

public class TimeTablePage extends GeneralPage {
    private final String sCheckPriceXpath = "//td[text()='%s']/following-sibling::td[text()='%s']/following-sibling::td/a[normalize-space()='check price']";
    private final String sBookTicketXpath = "//td[text()='%s']/following-sibling::td[text()='%s']/following-sibling::td/a[normalize-space()='book ticket']";

    public TicketPricePage checkPriceByStation(RailwayStation departStation, RailwayStation arriveStation) {
        By btnCheckPrice = By.xpath(String.format(sCheckPriceXpath, departStation.getValue(), arriveStation.getValue()));
        ElementUtils.scrollToElement(btnCheckPrice);
        ElementUtils.clickElement(btnCheckPrice);
        return new TicketPricePage();
    }

    public BookTicketPage bookTicketByStation(RailwayStation departStation, RailwayStation arriveStation) {
        By btnBookTicket = By.xpath(String.format(sBookTicketXpath, departStation.getValue(), arriveStation.getValue()));
        ElementUtils.scrollToElement(btnBookTicket);
        ElementUtils.clickElement(btnBookTicket);
        return new BookTicketPage();
    }

}
