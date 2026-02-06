package Railway;

import org.openqa.selenium.By;

import Common.ElementUtils;
import entity.Account;

public class LoginPage extends GeneralPage {
	private final By _txtUsername = By.xpath("//input[@id='username']");
	private final By _txtPassword = By.xpath("//input[@id='password']");
	private final By _btnLogin = By.xpath("//input[@value='login']");
	private final By _lblLoginErrorMsg = By.xpath("//p[@class='message error LoginForm']");
	private final By _linkResetPassword = By.xpath("//a[@href='/Account/ForgotPassword.cshtml']");
	
	public String getLoginErrorMessage() {
		return ElementUtils.getElementText(_lblLoginErrorMsg);
	}
	
	@SuppressWarnings("unchecked")
	public <T extends GeneralPage> T login(Account account) {
		ElementUtils.clearAndEnter(_txtUsername, account.getEmail());
		ElementUtils.enter(_txtPassword, account.getPassword());
		ElementUtils.scrollToElement(_btnLogin);
		ElementUtils.clickElement(_btnLogin);
		if (isLogoutDisplayed())
			return (T) new HomePage();
		return (T) new LoginPage();
	}
	
	public ResetPasswordPage clickResetPassword() {
		ElementUtils.clickElement(_linkResetPassword);
		return new ResetPasswordPage();
	}

}
