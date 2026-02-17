package railwayy;

import org.openqa.selenium.By;

import commonn.ElementUtils;

public class SetPasswordPage extends GeneralPage {
	private final By txtNewPassword = By.xpath("//input[@name='newPassword']");
	private final By txtConfirmPassword = By.xpath("//input[@name='confirmPassword']");
	private final By btnSubmit = By.xpath("//input[@value='Reset Password']");
	private final By lblMessageSuccess = By.className("success");
	private final By lblMessageError = By.className("error");
	private final By lblResetPasswodFormTitle = By.xpath("//*[contains(text(),'Password Change Form')]");
	private final By txtResetToken = By.xpath("//input[@title='Password reset token']");
	private final By lblErrorConfirmPassword = By.xpath("//label[@for='confirmPassword' and contains(@class,'validation-error')]");
	
	public String getMessageError() {
		return ElementUtils.getElementText(lblMessageError);
	}
	
	public String getMessageSuccess() {
		return ElementUtils.getElementText(lblMessageSuccess);
	}
	
	public boolean isResetPasswordTitleDisplay() {
		return ElementUtils.isElementDisplayed(lblResetPasswodFormTitle);
	}
	
	public String getResetToken() {
		return ElementUtils.getElementProperty(txtResetToken, "value");
	}
	
	public String getConfirmErrorMessage() {
		return ElementUtils.getElementText(lblErrorConfirmPassword);
	}
	
	public void setNewPassword(String newPassword, String confirmPassword) {
		ElementUtils.enter(txtNewPassword, newPassword);
		ElementUtils.enter(txtConfirmPassword, confirmPassword);
		ElementUtils.clickElement(btnSubmit);
	}

}
