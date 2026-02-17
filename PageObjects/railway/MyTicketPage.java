package railway;

import common.BrowserUtils;
import common.ElementUtils;
import org.openqa.selenium.By;

public class MyTicketPage extends GeneralPage {

	private final String sRowTicketXpathFormat = "//tr[td='%s' and td='%s' and td='%s' and td='%s' and td='%s']";

	public MyTicketPage cancelTicket(Ticket ticket) {
		if (!isTicketDisplayed(ticket)) {
			System.out.println("Ticket does not display");
			return this;
		}

		By btnCancel = By.xpath(String.format(sRowTicketXpathFormat, ticket.getDepartStation().getValue(),
				ticket.getArrivalStation().getValue(), ticket.getSeatType().getValue(),
				ticket.getDepartDate().format(Constant.DEFAULT_DATE_FORMATER), ticket.getTicketAmount())
				+ "//input[@value='Cancel']");
		ElementUtils.clickElement(btnCancel);
		BrowserUtils.acceptAlert();
		return this;
	}

	public boolean isTicketDisplayed(Ticket ticket) {
		By ticketRow = By.xpath(String.format(sRowTicketXpathFormat, ticket.getDepartStation().getValue(),
				ticket.getArrivalStation().getValue(), ticket.getSeatType().getValue(),
				ticket.getDepartDate().format(Constant.DEFAULT_DATE_FORMATER),
                ticket.getTicketAmount()));

		return ElementUtils.isElementDisplayed(ticketRow);
	}

}
