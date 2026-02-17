package guerrillaemail;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import common.ElementUtils;
import common.WaitUtils;
import railway.Constant;

public class GuerrillaEmailPage {
	private final By lblEmail = By.id("inbox-id");
	private final By tdEmailConfirm = By.xpath("//td[contains(text(),'Please confirm your account')]");
	private final By lnkConfirm = By.xpath("//a[contains(@href,'/Account/Confirm')]");
	private final By txtEmail = By.xpath("//span//input[@type='text']");
	private final By btnSetEmail = By.xpath("//button[@class='save button small']");
	private final By tdEmailResetPassword = By.xpath("//td[contains(text(),'Please reset your password')]");
	private final By lnkResetPassword = By.xpath("//a[contains(@href,'/Account/PasswordReset')]");
	
	public String getGuerrillaEmail() {
		return ElementUtils.getElementText(lblEmail) + "@sharklasers.com";
	}
	
	public GuerrillaEmailPage setEmail(String email) {
		ElementUtils.clickElement(lblEmail);
		ElementUtils.clearAndEnter(txtEmail, email);
		ElementUtils.clickElement(btnSetEmail);
		return this;
	}

	public void clickConfirmEmail(String email) {
		setEmail(email);
		ElementUtils.clickElement(tdEmailConfirm);
		ElementUtils.clickElement(lnkConfirm);
	}
	
	public String clickResetPasswordEmail(String email) {
		setEmail(email);
		ElementUtils.clickElement(tdEmailResetPassword);
		String resetPasswordToken = getResetToken();
		ElementUtils.clickElement(lnkResetPassword);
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
        return extractResetToken(bodyText);
	}

}
