package Railway;

import org.openqa.selenium.By;

import Common.ElementUtils;

public class ChangePasswordPage {
	private final By _txtCurrentPassword = By.id("currentPassword");
	private final By _txtNewPassword = By.id("newPassword");
	private final By _txtConfirmPassword = By.id("confirmPassword");
	private final By _btnChangePassword = By.xpath("//input[@value='Change Password']");
	
	public void changePassword(String currentPassword, String newPassword, String confirmPassword) {
		ElementUtils.enter(_txtCurrentPassword, currentPassword);
		ElementUtils.enter(_txtNewPassword, newPassword);
		ElementUtils.enter(_txtConfirmPassword, confirmPassword);
		ElementUtils.clickElement(_btnChangePassword);
	}
	
}
