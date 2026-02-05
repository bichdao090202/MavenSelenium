package Railway;

import org.testng.annotations.Test;

import BookTicket.TicketPricePage;
import Enums.MenuItem;

public class CheckPriceTest extends TestBase{
	
	@Test
	public void TC_CP01() {
		homePage.open();
		homePage.gotoPage(MenuItem.TICKET_PRICE);
	}

}
