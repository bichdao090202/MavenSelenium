package Railway;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import Common.ElementUtils;
import Common.WaitUtils;
import Constant.Constant;
import entity.Ticket;

public class BookingResultPage extends GeneralPage {

	private final By _tblResult = By.xpath("//table[contains(@class,'WideTable')]");
	private final By _lblTitle = By.xpath("//h1");

	public String getTitlePage() {
		return ElementUtils.getElementText(_lblTitle);
	}

	public void checkTicket(Ticket ticket) {
		WaitUtils.waitForVisible(_tblResult);
		WebElement table = Constant.WEBDRIVER.findElement(_tblResult);
		Map<String, Integer> headerMap = ElementUtils.getHeaderIndexMap(table);

		List<WebElement> rows = table.findElements(By.cssSelector("tbody tr"));
		if (rows.isEmpty()) {
			throw new RuntimeException("Ticket table has no data rows");
		}

		WebElement row = rows.get(1);

		Assert.assertEquals(ElementUtils.getCellText(row, headerMap, "depart station"),
				ticket.getDepartStation().getValue(), "Depart station is wrong");

		Assert.assertEquals(ElementUtils.getCellText(row, headerMap, "arrive station"),
				ticket.getArrivalStation().getValue(), "Arrive station is wrong");

		Assert.assertEquals(ElementUtils.getCellText(row, headerMap, "seat type"), ticket.getSeatType().getValue(),
				"Seat type is wrong");

		Assert.assertEquals(ElementUtils.getCellText(row, headerMap, "depart date"),
				ticket.getDepartDate().format(DateTimeFormatter.ofPattern(Constant.DATE_FORMAT)),
				"Depart date is wrong");

		Assert.assertEquals(ElementUtils.getCellText(row, headerMap, "amount"),
				String.valueOf(ticket.getTicketAmount()), "Amount ticket is wrong");
	}

}
