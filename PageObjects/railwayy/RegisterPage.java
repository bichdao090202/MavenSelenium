package railwayy;

import org.openqa.selenium.By;

import commonn.ElementUtils;
import railway.Account;

public class RegisterPage extends GeneralPage {
	private final By txtEmail = By.id("email");
	private final By txtPassword = By.id("password");
	private final By txtConfirmPassword = By.id("confirmPassword");
	private final By txtPid = By.id("pid");
	private final By btnRegister = By.xpath("//input[@value='Register']");
	private final By lblRegisterErrorMsg = By.xpath("//p[@class='message error']");
	private final By lblPasswordRegisterErrorMsg = By.xpath("//label[@for='password'and@class='validation-error']");
	private final By lblPidRegisterErrorMsg = By.xpath("//label[@for='pid'and@class='validation-error']");
	private final By lblSuccessMsg = By.xpath("//div[@id='content']");
	private final By lblThankYouMsg = By.xpath("//h1");
	
	public String getFormRegisterErrorMessage() {
		return ElementUtils.getElementText(lblRegisterErrorMsg);
	}
	
	public String getPasswordRegisterErrorMessage() {
		return ElementUtils.getElementText(lblPasswordRegisterErrorMsg);
	}
	
	public String getPidRegisterErrorMessage() {
		return ElementUtils.getElementText(lblPidRegisterErrorMsg);
	}
	
	public String getSuccessMessage() {
		return ElementUtils.getElementText(lblSuccessMsg);
	}
	
	public String getThankYouMessage() {
		return ElementUtils.getElementText(lblThankYouMsg);
	}
	
	public HomePage createAccount(Account account) {
		ElementUtils.scrollToElement(btnRegister);
		ElementUtils.enter(txtEmail, account.getEmail());
		ElementUtils.enter(txtPassword, account.getPassword());
		ElementUtils.enter(txtConfirmPassword, account.getPassword());
		ElementUtils.enter(txtPid, account.getPid());
		ElementUtils.clickElement(btnRegister);
		return new HomePage();
	}

}
