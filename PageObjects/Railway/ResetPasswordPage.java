package Railway;

import org.openqa.selenium.By;

import Common.ElementUtils;

public class ResetPasswordPage extends GeneralPage {
	private final By _txtEmail = By.id("email");
	private final By _btnSubmit = By.xpath("//input[@type='submit']");
	
	public void requestResetPassword(String email) {
		ElementUtils.enter(_txtEmail, email);
		ElementUtils.clickElement(_btnSubmit);
	}

}
