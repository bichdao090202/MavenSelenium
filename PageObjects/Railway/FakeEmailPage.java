package Railway;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Constant.Constant;

public class FakeEmailPage {
	private final By _lblEmail = By.id("inbox-id");
	private final By _tdEmailConfirm = By.xpath("//td[contains(text(),'thanhletraining03@gmail.com')]");
	private final By _linkConfirm = By.xpath("//a[contains(@href,'/Account/Confirm')]");
	private final By _inputEmail = By.xpath("//span//input[@type='text']");
	
	
	private WebElement getLblEmail() {
		return Constant.WEBDRIVER.findElement(_lblEmail);
	}
	
	private WebElement getTdEmailConfirm() {
		return Constant.WEBDRIVER.findElement(_tdEmailConfirm);
	}
	
	private WebElement getLinkConfirm() {
		return Constant.WEBDRIVER.findElement(_linkConfirm);
	}
	
	public String getFakeEmail() {
		return this.getLblEmail().getText()+"@sharklasers.com";
	}
	
	public void openConfirmEmail() {
		getTdEmailConfirm().click();
	}
	
	public void clickConfirmLink() {
		getLinkConfirm().click();
	}
	
	
	

}
