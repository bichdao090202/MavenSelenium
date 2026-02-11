package railway;

import org.openqa.selenium.By;

import common.ElementUtils;

public class TicketPricePage extends GeneralPage {
	private final By lblPageTitle = By.xpath("//h1");
	private final By lblTableTitle = By.xpath("//tr[@class='TableSmallHeader']");
	
	public String getPageTitle() {
		return ElementUtils.getElementText(lblPageTitle);
	}
	
	public String getTableTitle() {
		return ElementUtils.getElementText(lblTableTitle);
	}

	
	
}
