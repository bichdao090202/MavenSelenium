package FakeEmail;

import org.openqa.selenium.By;

import Common.ElementUtils;
import Railway.SetPasswordPage;

public class FakeEmailPage {
	private final By _lblEmail = By.id("inbox-id");
	private final By _tdEmailConfirm = By.xpath("//td[contains(text(),'Please confirm your account')]");
	private final By _linkConfirm = By.xpath("//a[contains(@href,'/Account/Confirm')]");
	private final By _inputEmail = By.xpath("//span//input[@type='text']");
	private final By _btnSetEmail = By.xpath("//button[@class='save button small']");
	private final By _tdEmailResetPassword = By.xpath("//td[contains(text(),'Please reset your password')]");
	private final By _linkResetPassword = By.xpath("//a[contains(@href,'/Account/PasswordReset')]");
	
	public String getFakeEmail() {
		return ElementUtils.getElementText(_btnSetEmail) + "@sharklasers.com";
	}
	
	public void setEmail(String email) {
		ElementUtils.clickElement(_lblEmail);
		ElementUtils.clearAndEnter(_inputEmail, email);
		ElementUtils.clickElement(_btnSetEmail);
	}

	public void clickConfirmEmail(String email) {
		setEmail(email);
		ElementUtils.clickElement(_tdEmailConfirm);
		ElementUtils.clickElement(_linkConfirm);
	}
	
	public void clickResetPasswordEmail(String email) {
		setEmail(email);
		ElementUtils.clickElement(_tdEmailResetPassword);
		ElementUtils.clickElement(_linkResetPassword);
	}

}
