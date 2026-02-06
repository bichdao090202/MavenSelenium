package Railway;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Common.ElementUtils;
import Constant.Constant;

public class TicketPricePage extends GeneralPage {
	private final By _linkCheckPrice = By.xpath("//a[@href='TicketPricePage.cshtml?id1=6&id2=5']");
	
	private By checkPriceLink(String from, String to) {
        return By.xpath("//li[contains(text(),'" + from + " to " + to + "')]/../following-sibling::td/a[text()='Check Price']");
    }
	
	
	public WebElement getCheckLink() {
		return Constant.WEBDRIVER.findElement(_linkCheckPrice);
	}
	
	public TicketPriceDetailPage clickCheckPrice(String from, String to) {
        WebElement link = Constant.WEBDRIVER.findElement(checkPriceLink(from, to));
        link.click();
        return new TicketPriceDetailPage();
    }

	
	public TicketPricePage checkPrice() {
		ElementUtils.scrollToElement(_linkCheckPrice);
		this.getCheckLink().click();
		return new TicketPricePage();
	}

}
