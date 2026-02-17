package railwayy;

import org.openqa.selenium.By;

import commonn.ElementUtils;
import railway.Account;

public class LoginPage extends GeneralPage {
	private final By txtUsername = By.xpath("//input[@id='username']");
	private final By txtPassword = By.xpath("//input[@id='password']");
	private final By btnLogin = By.xpath("//input[@value='login']");
	private final By lblLoginErrorMsg = By.xpath("//p[@class='message error LoginForm']");
	private final By linkResetPassword = By.xpath("//a[@href='/Account/ForgotPassword.cshtml']");

	public String getLoginErrorMessage() {
		return ElementUtils.getElementText(lblLoginErrorMsg);
	}

//	public GeneralPage login(Account account) {
//		ElementUtils.clearAndEnter(txtUsername, account.getEmail());
//		ElementUtils.enter(txtPassword, account.getPassword());
//		ElementUtils.scrollToElement(btnLogin);
//		ElementUtils.clickElement(btnLogin);
//		if (isLogoutDisplayed())
//			return new HomePage();
//		return new LoginPage();
//	}

	@SuppressWarnings("unchecked")
	public <T extends GeneralPage> T login(Account account) {
		ElementUtils.clearAndEnter(txtUsername, account.getEmail());
		ElementUtils.enter(txtPassword, account.getPassword());
		ElementUtils.scrollToElement(btnLogin);
		ElementUtils.clickElement(btnLogin);
		if (isLogoutDisplayed())
			return (T) new HomePage();
		return (T) new LoginPage();
	}

	public ResetPasswordPage clickResetPassword() {
		ElementUtils.clickElement(linkResetPassword);
		return new ResetPasswordPage();
	}

}
