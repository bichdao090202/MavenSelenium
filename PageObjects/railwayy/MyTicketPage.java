package railwayy;

import org.openqa.selenium.By;

import commonn.BrowserUtils;
import commonn.ElementUtils;
import railway.Constant;
import railway.Ticket;

public class MyTicketPage extends GeneralPage {

	private final String sRowTicketXpathFormat = "//tr[td='%s' and td='%s' and td='%s' and td='%s' and td='%s']";

	public void cancelTicket(Ticket ticket) {
		if (!isTicketDisplayed(ticket)) {
			System.out.println("Ticket does not display");
			return;
		}

		By btnCancel = By.xpath(String.format(sRowTicketXpathFormat, ticket.getDepartStation().getValue(),
				ticket.getArrivalStation().getValue(), ticket.getSeatType().getValue(),
				ticket.getDepartDate().format(Constant.DEFAULT_DATE_FORMATER), String.valueOf(ticket.getTicketAmount()))
				+ "//input[@value='Cancel']");
		ElementUtils.clickElement(btnCancel);
		BrowserUtils.acceptAlert();
	}

	public boolean isTicketDisplayed(Ticket ticket) {
		By ticketRow = By.xpath(String.format(sRowTicketXpathFormat, ticket.getDepartStation().getValue(),
				ticket.getArrivalStation().getValue(), ticket.getSeatType().getValue(),
				ticket.getDepartDate().format(Constant.DEFAULT_DATE_FORMATER),
				String.valueOf(ticket.getTicketAmount())));

		return ElementUtils.isElementDisplayed(ticketRow);
	}

}
