package railway;

import org.openqa.selenium.By;

import common.ElementUtils;

public class ResetPasswordPage extends GeneralPage {
	private final By txtEmail = By.id("email");
	private final By btnSubmit = By.xpath("//input[@type='submit']");
	
	public ResetPasswordPage requestResetPassword(String email) {
		ElementUtils.enter(txtEmail, email);
		ElementUtils.clickElement(btnSubmit);
		return this;
	}

}
