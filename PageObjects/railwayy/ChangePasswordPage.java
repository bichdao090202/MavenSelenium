package railwayy;

import org.openqa.selenium.By;

import commonn.ElementUtils;

public class ChangePasswordPage {
	private final By txtCurrentPassword = By.id("currentPassword");
	private final By txtNewPassword = By.id("newPassword");
	private final By txtConfirmPassword = By.id("confirmPassword");
	private final By btnChangePassword = By.xpath("//input[@value='Change Password']");
	
	public void changePassword(String currentPassword, String newPassword, String confirmPassword) {
		ElementUtils.enter(txtCurrentPassword, currentPassword);
		ElementUtils.enter(txtNewPassword, newPassword);
		ElementUtils.enter(txtConfirmPassword, confirmPassword);
		ElementUtils.clickElement(btnChangePassword);
	}
	
}
