package Railway;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Common.Utilities;
import Constant.Constant;
import entity.Account;

public class RegisterPage extends GeneralPage {
	private final By _txtEmail = By.id("email");
	private final By _txtPassword = By.id("password");
	private final By _txtConfirmPassword = By.id("confirmPassword");
	private final By _txtPid = By.id("pid");
	private final By _btnRegister = By.xpath("//input[@value='Register']");
	private final By _lblRegisterErrorMsg = By.xpath("//p[@class='message error']");
	private final By _lblPasswordRegisterErrorMsg = By.xpath("//label[@for='password'and@class='validation-error']");
	private final By _lblPidRegisterErrorMsg = By.xpath("//label[@for='pid'and@class='validation-error']");
	private final By _lblSuccessMsg = By.xpath("//div[@id='content']");
	private final By _lblThankYouMsg = By.xpath("//h1");
	
	public WebElement getTxtUsername() {
		return Constant.WEBDRIVER.findElement(_txtEmail);
	}

	public WebElement getTxtPassword() {
		return Constant.WEBDRIVER.findElement(_txtPassword);
	}
	
	public WebElement getTxtConfirmPassword() {
		return Constant.WEBDRIVER.findElement(_txtConfirmPassword);
	}
	
	public WebElement getTxtPid() {
		return Constant.WEBDRIVER.findElement(_txtPid);
	}
	
	public WebElement getBtnRegister() {
		return Constant.WEBDRIVER.findElement(_btnRegister);
	}
	
	public void setUsername(String username) {
		this.getTxtUsername().sendKeys(username);
	}
	
	public void setPassword(String password) {
		this.getTxtPassword().sendKeys(password);
	}
	
	public void setConfirmPassword(String password) {
		this.getTxtConfirmPassword().sendKeys(password);
	}
	
	public void setPid(String pid) {
		this.getTxtPid().sendKeys(pid);
	}
	
	public void clickRegister() {
		this.getBtnRegister().click();
	}
	
	public WebElement getLblFormRegisterErrorMessage() {
		return Constant.WEBDRIVER.findElement(_lblRegisterErrorMsg);
	}
	
	public String getFormRegisterErrorMessage() {
		
		return this.getLblFormRegisterErrorMessage().getText();
	}
	
	public WebElement getLblPasswordRegisterErrorMessage() {
		return Constant.WEBDRIVER.findElement(_lblPasswordRegisterErrorMsg);
	}
	
	public String getPasswordRegisterErrorMessage() {
		return this.getLblPasswordRegisterErrorMessage().getText();
	}
	
	public WebElement getLblPidRegisterErrorMessage() {
		return Constant.WEBDRIVER.findElement(_lblPidRegisterErrorMsg);
	}
	
	public String getPidRegisterErrorMessage() {
		return this.getLblPidRegisterErrorMessage().getText();
	}
	
	public WebElement getLblSuccessMsg() {
		return Constant.WEBDRIVER.findElement(_lblSuccessMsg);
	}
	
	public String getSuccessMessage() {
		return getLblSuccessMsg().getText();
	}
	
	public WebElement getLblThankYouMsg() {
		return Constant.WEBDRIVER.findElement(_lblThankYouMsg);
	}
	
	public String getThankYouMessage() {
		return getLblThankYouMsg().getText();
	}
	
	public HomePage createAccount(Account account) {
		Utilities.scrollToElement(getBtnRegister());
		this.getTxtUsername().sendKeys(account.getEmail());
		this.getTxtPassword().sendKeys(account.getPassword());
		this.getTxtConfirmPassword().sendKeys(account.getPassword());
		this.getTxtPid().sendKeys(account.getPid());
		this.getBtnRegister().click();
		return new HomePage();
	}

}
