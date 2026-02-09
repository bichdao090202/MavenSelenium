package FakeEmail;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Common.ElementUtils;
import Common.WaitUtils;
import Constant.Constant;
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
		return ElementUtils.getElementText(_lblEmail) + "@sharklasers.com";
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
	
	public String clickResetPasswordEmailAndReturnToken(String email) {
		setEmail(email);
		ElementUtils.clickElement(_tdEmailResetPassword);
		String resetPasswordToken = getResetToken();
		ElementUtils.clickElement(_linkResetPassword);
		return resetPasswordToken;
	}
	
	public static String extractResetToken(String emailBodyText) {
	    Pattern pattern = Pattern.compile("The token is:\\s*([A-Za-z0-9+/=]+)");
	    Matcher matcher = pattern.matcher(emailBodyText);

	    if (matcher.find()) {
	        return matcher.group(1);
	    }
	    return null;
	}
	
	public String getResetToken() {
		WaitUtils.waitForVisible(By.cssSelector(".email_body"));
		WebElement emailBody = Constant.WEBDRIVER.findElement(By.cssSelector(".email_body"));
		String bodyText = emailBody.getText();
		String token = extractResetToken(bodyText);
		return token;
	}


}
