package Railway;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Constant.Constant;

public class FakeEmailPage {
	private final By _lblEmail = By.id("inbox-id");
	private final By _tdEmailConfirm = By.xpath("//td[contains(text(),'thanhletraining03@gmail.com')]");
	private final By _linkConfirm = By.xpath("//a[contains(@href,'/Account/Confirm')]");
	private final By _inputEmail = By.xpath("//span//input[@type='text']");
	private final By _btnSetEmail = By.xpath("//button[@class='save button small']");
	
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
	
	public void clickConfirmEmail(String email) {
		getLblEmail().click();
		Constant.WEBDRIVER.findElement(_inputEmail).clear();
		Constant.WEBDRIVER.findElement(_inputEmail).sendKeys(email);
		Constant.WEBDRIVER.findElement(_btnSetEmail).click();
		try {
			Thread.sleep(7000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		getTdEmailConfirm().click();
//		Constant.WEBDRIVER.switchTo().frame("aswift_1");
//		clickConfirmLink();		
//		Constant.WEBDRIVER.switchTo().defaultContent();
		
		
		Constant.WEBDRIVER.switchTo().frame(Constant.WEBDRIVER.findElement(By.xpath("//iframe[@id='aswift_1']")));
		
		Constant.WEBDRIVER.switchTo().frame(Constant.WEBDRIVER.findElement(_linkConfirm));
		
//		clickConfirmLink();		
		Constant.WEBDRIVER.switchTo().defaultContent();
		
	}
	
	
	

}
