package Railway;

import org.openqa.selenium.By;

import Common.ElementUtils;
import Enums.RailwayStation;

public class TimeTablePage extends GeneralPage {
	public TicketPricePage checkPriceByStation(RailwayStation departStaion, RailwayStation arriveStation) {
		By btnCheckPrice = By.xpath(
		        "//tr[td[2]='" + departStaion.getValue() + "' and td[3]='" + arriveStation.getValue() + "']//a[text()='check price']"
			    );
		ElementUtils.scrollToElement(btnCheckPrice);
		ElementUtils.clickElement(btnCheckPrice);
		return new TicketPricePage();
	}
	
	public BookTicketPage bookTicketByStation(RailwayStation departStaion, RailwayStation arriveStation) {
		By btnCheckPrice = By.xpath(
		        "//tr[td[2]='" + departStaion.getValue() + "' and td[3]='" + arriveStation.getValue() + "']//a[text()='book ticket']"
			    );
		ElementUtils.scrollToElement(btnCheckPrice);
		ElementUtils.clickElement(btnCheckPrice);
		return new BookTicketPage();
	}
	

}
