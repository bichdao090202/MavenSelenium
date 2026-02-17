package railwayy;

import org.openqa.selenium.By;

import commonn.ElementUtils;
import railway.Constant;

public class HomePage extends GeneralPage {
	private final By lblHomeTitle = By.xpath("//h1");
	private final By lnkRegister = By.xpath("//a[@href='/Account/Register.cshtml' and contains(text(),'account')]");
	
	public HomePage open() {
		Constant.WEBDRIVER.navigate().to(Constant.RAILWAY_URL);
		return this;
	}

	public boolean isHomePage() {
		return Constant.HOME_TITLE.equals(ElementUtils.getElementText(lblHomeTitle));
	}
	
	public boolean isRegisterLinkShow() {
		return ElementUtils.isElementDisplayed(lnkRegister);
	}
	
	public RegisterPage clickCreateAccountLink() {
		ElementUtils.clickElement(lnkRegister);
		return new RegisterPage();
	}

}
