package Railway;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Common.ElementUtils;
import Constant.Constant;
import Enums.MenuItem;
import FakeEmail.FakeEmailPage;

public abstract class GeneralPage {
	private String menuTab = "//div[@id='menu']//li/a[span[text()='%s']]";

	private final By tabLogout = By.xpath("//div[@id='menu']//a[@href='/Account/Logout']");
	private final By lbWelcomeMessage = By.xpath("//div[@class='account']/strong");

	protected WebElement getLbWelcomeMessage() {
		return Constant.WEBDRIVER.findElement(lbWelcomeMessage);
	}

	public String getWelcomeMessage() {
		return ElementUtils.getElementText(lbWelcomeMessage);
	}

	protected WebElement getMenuItem(MenuItem item) {
		By byTab = By.xpath(String.format(menuTab, item.getValueTab()));
		return Constant.WEBDRIVER.findElement(byTab);
	}

	@SuppressWarnings("unchecked")
	public <T extends GeneralPage> T gotoPage(MenuItem item) {
		this.getMenuItem(item).click();
		switch (item) {
		case LOGIN:
			return (T) new LoginPage();
		case TICKET_PRICE:
			return (T) new TicketPricePage();
		case BOOK_TICKET:
			return (T) new BookTicketPage();
		case REGISTER:
			return (T) new RegisterPage();
		case FAQ:
			return (T) new FAQPage();
		case HOME:
			return (T) new HomePage();
		case TIMETABLE:
			return (T) new TimeTablePage();
		default:
			return (T) new HomePage() ;
		}
	}

	public FakeEmailPage gotoFakeEmailPage(String fakeEmailPageLink) {
		Constant.WEBDRIVER.navigate().to(fakeEmailPageLink);
		return new FakeEmailPage();
	}

	public boolean isLogoutDisplayed() {
		try {
			return Constant.WEBDRIVER.findElement(tabLogout).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

}
