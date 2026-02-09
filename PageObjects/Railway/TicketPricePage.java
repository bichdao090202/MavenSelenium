package Railway;

import org.openqa.selenium.By;

import Common.ElementUtils;

public class TicketPricePage extends GeneralPage {
	private final By title = By.xpath("//h1");
	private final By lblTitleTable = By.xpath("//tr[@class='TableSmallHeader']");
	
	public String getPageTitle() {
		return ElementUtils.getElementText(title);
	}
	
	public String getTableTitle() {
		return ElementUtils.getElementText(lblTitleTable);
	}

	
	
}
