package Railway;

import org.openqa.selenium.By;

import Common.ElementUtils;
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
	
	public String getFormRegisterErrorMessage() {
		return ElementUtils.getElementText(_lblRegisterErrorMsg);
	}
	
	public String getPasswordRegisterErrorMessage() {
		return ElementUtils.getElementText(_lblPasswordRegisterErrorMsg);
	}
	
	public String getPidRegisterErrorMessage() {
		return ElementUtils.getElementText(_lblPidRegisterErrorMsg);
	}
	
	public String getSuccessMessage() {
		return ElementUtils.getElementText(_lblSuccessMsg);
	}
	
	public String getThankYouMessage() {
		return ElementUtils.getElementText(_lblThankYouMsg);
	}
	
	public HomePage createAccount(Account account) {
		ElementUtils.scrollToElement(_btnRegister);
		ElementUtils.enter(_txtEmail, account.getEmail());
		ElementUtils.enter(_txtPassword, account.getPassword());
		ElementUtils.enter(_txtConfirmPassword, account.getPassword());
		ElementUtils.enter(_txtPid, account.getPid());
		ElementUtils.clickElement(_btnRegister);
		return new HomePage();
	}

}
