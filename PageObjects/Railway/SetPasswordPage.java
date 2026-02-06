package Railway;

import org.openqa.selenium.By;

import Common.ElementUtils;

public class SetPasswordPage extends GeneralPage {
	private final By _txtNewPassword = By.xpath("//input[@name='newPassword']");
	private final By _txtConfirmPassword = By.xpath("//input[@name='confirmPassword']");
	private final By _btnSubmit = By.xpath("//input[@value='Reset Password']");
	private final By _lblMessageSuccess = By.className("success");
	private final By _lblMessageError = By.className("error");
	private final By _titleResetPasswodForm = By.xpath("//*[contains(text(),'Password Change Form')]");
	private final By _txtResetToken = By.xpath("//input[@id='resetToken']");
	
	public String getMessageError() {
		return ElementUtils.getElementText(_lblMessageError);
	}
	
	public String getMessageSuccess() {
		return ElementUtils.getElementText(_lblMessageSuccess);
	}
	
	public boolean isResetPasswordTitleDisplay() {
		return ElementUtils.isElementDisplayed(_titleResetPasswodForm);
	}
	
	public String getResetToken() {
		return ElementUtils.getElementText(_txtResetToken);
	}
	
	public void setNewPassword(String newPassword) {
		ElementUtils.enter(_txtNewPassword, newPassword);
		ElementUtils.enter(_txtConfirmPassword, newPassword);
		ElementUtils.clickElement(_btnSubmit);
	}

}
