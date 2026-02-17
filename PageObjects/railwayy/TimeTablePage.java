package railwayy;

import org.openqa.selenium.By;

import commonn.ElementUtils;
import railway.RailwayStation;

public class TimeTablePage extends GeneralPage {
	private String sCheckPriceXpath = "//td[text()='%s']/following-sibling::td[text()='%s']/following-sibling::td/a[normalize-space()='check price']";
	private String sBookTicketXpath = "//td[text()='%s']/following-sibling::td[text()='%s']/following-sibling::td/a[normalize-space()='book ticket']";

	public TicketPricePage checkPriceByStation(RailwayStation departStaion, RailwayStation arriveStation) {
		By btnCheckPrice = By.xpath(String.format(sCheckPriceXpath, departStaion.getValue(), arriveStation.getValue()));
		ElementUtils.scrollToElement(btnCheckPrice);
		ElementUtils.clickElement(btnCheckPrice);
		return new TicketPricePage();
	}

	public BookTicketPage bookTicketByStation(RailwayStation departStaion, RailwayStation arriveStation) {
		By btnBookTicket = By.xpath(String.format(sBookTicketXpath, departStaion.getValue(), arriveStation.getValue()));
		ElementUtils.scrollToElement(btnBookTicket);
		ElementUtils.clickElement(btnBookTicket);
		return new BookTicketPage();
	}

}
