package Railway;

import org.testng.annotations.Test;

import BookTicket.TicketPricePage;

public class CheckPriceTest extends GeneralTest{
	
	@Test
	public void TC_CP01() {
		HomePage homePage = new HomePage();
		homePage.open();
		TicketPricePage ticketPricePage = homePage.gotoTicketPricePage();
		ticketPricePage.checkPrice();
	}

}
