package Railway;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Common.Utilities;
import Constant.Constant;
import entity.Account;

public class LoginPage extends GeneralPage {
	private final By _txtUsername = By.xpath("//input[@id='username']");
	private final By _txtPassword = By.xpath("//input[@id='password']");
	private final By _btnLogin = By.xpath("//input[@value='login']");
	private final By _lblLoginErrorMsg = By.xpath("//p[@class='message error LoginForm']");
	
	public WebElement getTxtUsername() {
		return Constant.WEBDRIVER.findElement(_txtUsername);
	}

	public WebElement getTxtPassword() {
		return Constant.WEBDRIVER.findElement(_txtPassword);
	}
	
	public WebElement getBtnLogin() {
		return Constant.WEBDRIVER.findElement(_btnLogin);
	}
	
	public WebElement getLblLoginErrorMessage() {
		return Constant.WEBDRIVER.findElement(_lblLoginErrorMsg);
	}
	
	public String getLoginErrorMessage() {
		return this.getLblLoginErrorMessage().getText();
	}
		
	public void setUsername(String username) {
		this.getTxtUsername().sendKeys(username);
	}
	
	public void setPassword(String password) {
		this.getTxtPassword().sendKeys(password);
	}
	
	public void clickLogin() {
		this.getBtnLogin().click();
	}
	
	@SuppressWarnings("unchecked")
	public <T extends GeneralPage> T login(Account account) {
		this.getTxtUsername().clear();
		this.getTxtUsername().sendKeys(account.getEmail());
		this.getTxtPassword().clear();
		this.getTxtPassword().sendKeys(account.getPassword());
		Utilities.scrollToElement(getBtnLogin());
		this.getBtnLogin().click();
		if (isLogoutDisplayed())
			return (T) new HomePage();
		return (T) new LoginPage();
	}

}
