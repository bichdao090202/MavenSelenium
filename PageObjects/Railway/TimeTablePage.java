package Railway;

import org.openqa.selenium.By;

import Common.ElementUtils;
import Enums.RailwayStation;

public class TimeTablePage extends GeneralPage {
	private By btnCheckPrice = By.xpath(
			"//td[text()='%s']//following-sibling::td[text()='%s']//following-sibling::td//a[text()='check price']");
	private By btnBookTicket = By.xpath(
			"//td[text()='%s']//following-sibling::td[text()='%s']//following-sibling::td//a[text()='book ticket']");

	public TicketPricePage checkPriceByStation(RailwayStation departStaion, RailwayStation arriveStation) {
		By btnCheckPrice = By.xpath("//tr[td[2]='" + departStaion.getValue() + "' and td[3]='"
				+ arriveStation.getValue() + "']//a[text()='check price']");
		ElementUtils.scrollToElement(btnCheckPrice);
		ElementUtils.clickElement(btnCheckPrice);
		return new TicketPricePage();
	}

	public BookTicketPage bookTicketByStation(RailwayStation departStaion, RailwayStation arriveStation) {
		By btnCheckPrice = By.xpath("//tr[td[2]='" + departStaion.getValue() + "' and td[3]='"
				+ arriveStation.getValue() + "']//a[text()='book ticket']");
		ElementUtils.scrollToElement(btnCheckPrice);
		ElementUtils.clickElement(btnCheckPrice);
		return new BookTicketPage();
	}

}
