package Railway;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import BookTicket.TicketPricePage;
import Common.Utilities;
import Constant.Constant;

public abstract class GeneralPage {
	private final By tabLogin = By.xpath("//div[@id='menu']//a[@href='/Account/Login.cshtml']");
	private final By tabLogout = By.xpath("//div[@id='menu']//a[@href='/Account/Logout']");
	private final By tabFAQ = By.xpath("//div[@id='menu']//a[@href='/Page/FAQ.cshtml']");
	private final By tabRegister = By.xpath("//div[@id='menu']//a[@href='/Account/Register.cshtml']");
	private final By tabTicketPrice = By.xpath("//div[@id='menu']//a[@href='/Page/TrainPriceListPage.cshtml']");
	private final By lbWelcomeMessage = By.xpath("//div[@class='account']/strong");
	
	protected WebElement getTabLogin() {
		return Constant.WEBDRIVER.findElement(tabLogin);
	}
	
	protected WebElement getTabLougout() {
		return Constant.WEBDRIVER.findElement(tabLogout);
	}
	
	protected WebElement getTabFAQ() {
		return Constant.WEBDRIVER.findElement(tabFAQ);
	}
	
	protected WebElement getTabTicketPrice() {
		return Constant.WEBDRIVER.findElement(tabTicketPrice);
	}
	
	protected WebElement getTabRegister() {
		return Constant.WEBDRIVER.findElement(tabRegister);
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
	
	public FAQPage gotoFAQPage() {
		this.getTabFAQ().click();;
		return new FAQPage();
	}
	
	public RegisterPage gotoRegisterPage() {
		this.getTabRegister().click();;
		return new RegisterPage();
	}
	
	public FakeEmailPage gotoFakeEmailPage(String fakeEmailPageLink) {
		Constant.WEBDRIVER.navigate().to(fakeEmailPageLink);
		return new FakeEmailPage();
	}
	
	public boolean isLogoutDisplayed() {
		return Constant.WEBDRIVER.findElements(tabLogout).size() > 0;
	}
	
	public void logout() {
		if (isLogoutDisplayed())
			this.getTabLougout().click();
	}
	
	
	
	
	
	
}
