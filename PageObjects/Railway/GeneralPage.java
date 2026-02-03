package Railway;


import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import BookTicket.TicketPricePage;
import Constant.Constant;

public class GeneralPage {
	private final By tabLogin = By.xpath("//div[@id='menu']//a[@href='/Account/Login.cshtml']");
	private final By tabLogout = By.xpath("//div[@id='menu']//a[@href='/Account/Logout']");
	private final By tabTicketPrice = By.xpath("//div[@id='menu']//a[@href='/Page/TrainPriceListPage.cshtml']");
	private final By lbWelcomeMessage = By.xpath("//div[@class='account']/strong");
	
	protected WebElement getTabLogin() {
		return Constant.WEBDRIVER.findElement(tabLogin);
	}
	
	protected WebElement getTabLougout() {
		return Constant.WEBDRIVER.findElement(tabLogout);
	}
	
	protected WebElement getTabTicketPrice() {
		return Constant.WEBDRIVER.findElement(tabTicketPrice);
	}
	
	protected WebElement getLbWelcomeMessage() {
		return Constant.WEBDRIVER.findElement(lbWelcomeMessage);
	}
	
	public String getWelcomeMessage() {
		return this.getLbWelcomeMessage().getText();
	}
	
	public LoginPage gotoLoginPage() {
		this.getTabLogin().click();
		return new LoginPage();
	}
	
	public TicketPricePage gotoTicketPricePage() {
		this.getTabTicketPrice().click();;
		return new TicketPricePage();
	}
	
	public boolean isLogoutDisplayed() {
	    try {
	        return this.getTabLougout().isDisplayed();
	    } catch (NoSuchElementException e) {
	        return false;
	    }
	}
	
	
	
	
	
}
