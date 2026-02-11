package railway;

import org.openqa.selenium.By;

import common.ElementUtils;

public class HomePage extends GeneralPage {
	private By lblHomeTitle = By.xpath("//h1");

	public HomePage open() {
		Constant.WEBDRIVER.navigate().to(Constant.RAILWAY_URL);
		return this;
	}

	public boolean isHomePage() {
		return Constant.HOME_TITLE.equals(ElementUtils.getElementText(lblHomeTitle));
	}

}
