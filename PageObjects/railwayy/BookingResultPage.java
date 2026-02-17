package railwayy;

import org.openqa.selenium.By;

import commonn.ElementUtils;

public class BookingResultPage extends GeneralPage {

	private final By lblTitle = By.xpath("//h1");
	private final String sCellValueFomartByHeader = "//tr/td[position() = count(//th[.='%s']/preceding-sibling::th) + 1]";

	public String getTitlePage() {
		return ElementUtils.getElementText(lblTitle);
	}

	public String getCellStringByHeader(String header) {
		By valueLocator = By.xpath(String.format(sCellValueFomartByHeader, header));
		return ElementUtils.getElementText(valueLocator);
	}

}
