package railwayy;

import org.openqa.selenium.By;

import commonn.ElementUtils;

public class ResetPasswordPage extends GeneralPage {
	private final By txtEmail = By.id("email");
	private final By btnSubmit = By.xpath("//input[@type='submit']");
	
	public void requestResetPassword(String email) {
		ElementUtils.enter(txtEmail, email);
		ElementUtils.clickElement(btnSubmit);
	}

}
