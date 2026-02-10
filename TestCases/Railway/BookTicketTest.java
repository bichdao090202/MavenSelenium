package Railway;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import Common.DateTimeUtils;
import Constant.Constant;
import Enums.MenuItem;
import Enums.RailwayStation;
import Enums.SeatType;
import entity.Account;
import entity.Ticket;

public class BookTicketTest extends TestBase {
	private static final Logger Log = LogManager.getLogger(LoginPage.class);

	/**
	 * User can book 1 ticket at a time
	 */
	@Test
	public void TC12_BookTicket() {
		String actualMsg;
		String expectedMsg  = Constant.BOOK_TICKET_SUCCESS;
		Ticket ticket = new Ticket(DateTimeUtils.getNextDate(2),RailwayStation.NHA_TRANG, RailwayStation.HUE, SeatType.SOFT_BED_AIR_CONDITIONER, 1);

		Log.info("Pre-condition: an actived account is existing");
		Account account = new Account(Constant.USERNAME, Constant.PASSWORD);
		
		Log.info("TC12 - User can book 1 ticket at a time");
		Log.info("Step1 - Navigate to QA Railway Website");
		homePage.open();
		
		Log.info("Step2 - Login with a valid account");
		homePage.gotoPage(MenuItem.LOGIN);
		generalPage = loginPage.login(account);
		
		Log.info("Step3 - Click on \"Book ticket\" tab");
		bookTicketPage = homePage.gotoPage(MenuItem.BOOK_TICKET);
		
		Log.info("Step4 - Select the next 2 days from \"Depart date\"");
		Log.info("Step5 - Select Depart from \"Nha Trang\" and Arrive at \"Huế\"");
		Log.info("Step6 - Select \"Soft bed with air conditioner\" for \"Seat type\"");
		Log.info("Step7 - Select \"1\" for \"Ticket amount\"");
		Log.info("Step8 - Click on \"Book ticket\" button");
		bookingResultPage = bookTicketPage.setTicket(ticket);

		Log.info("Verify that Message " + expectedMsg + " displays.");
		actualMsg = bookingResultPage.getTitlePage();
		Assert.assertEquals(actualMsg, expectedMsg, "Title is not displayed as expected");
		
		Log.info("Verify that Ticket information display correctly (Depart Date,  Depart Station,  Arrive Station,  Seat Type,  Amount)");
		bookingResultPage.checkTicket(ticket);
	}
	
	/**
	 * User can book many tickets at a time
	 */
	@Test
	public void TC13_BookManyTicket() {
		String actualMsg;
		String expectedMsg  = Constant.BOOK_TICKET_SUCCESS;
		Ticket ticket = new Ticket(DateTimeUtils.getNextDate(25),RailwayStation.NHA_TRANG, RailwayStation.SAI_GON, SeatType.SOFT_SEAT_AIR_CONDITIONER, 5);

		Log.info("Pre-condition: an actived account is existing");
		Account account = new Account(Constant.USERNAME, Constant.PASSWORD);
		
		Log.info("TC13 - User can book many tickets at a time");
		Log.info("Step1 - Navigate to QA Railway Website");
		homePage.open();
		
		Log.info("Step2 - Login with a valid account");
		homePage.gotoPage(MenuItem.LOGIN);
		generalPage = loginPage.login(account);
		
		Log.info("Step3 - Click on \"Book ticket\" tab");
		bookTicketPage = homePage.gotoPage(MenuItem.BOOK_TICKET);
		
		Log.info("Step4 - Select the next 25 days from \"Depart date\"");
		Log.info("Step5 - Select \"Nha Trang\" for \"Depart from\" and \"Sài Gòn\" for \"Arrive at\".");
		Log.info("Step6 - Select \"Soft seat with air conditioner\" for \"Seat type\"");
		Log.info("Step7 - Select \"5\" for \"Ticket amount\"");
		Log.info("Step8 - Click on \"Book ticket\" button");
		bookingResultPage = bookTicketPage.setTicket(ticket);

		Log.info("Verify that Message " + expectedMsg + " displays.");
		actualMsg = bookingResultPage.getTitlePage();
		Assert.assertEquals(actualMsg, expectedMsg, "Title is not displayed as expected");
		
		Log.info("Verify that Ticket information display correctly (Depart Date,  Depart Station,  Arrive Station,  Seat Type,  Amount)");
		bookingResultPage.checkTicket(ticket);
	}
	
	/**
	 * User can check price of ticket from Timetable
	 */
	@Test
	public void TC14_CheckTicketPrice() {
		String expectedTicketPageTitle = "Ticket Price";
		RailwayStation depart = RailwayStation.DA_NANG;
		RailwayStation arrive = RailwayStation.SAI_GON;
		String expectedTicketTableTitle = String.format(Constant.TICKET_TITLE_TABLE_FORMAT, depart.getValue(), arrive.getValue());
		
		Log.info("Pre-condition: an actived account is existing");
		Account account = new Account(Constant.USERNAME, Constant.PASSWORD);
		
		Log.info("TC14 - User can check price of ticket from Timetable");
		Log.info("Step1 - Navigate to QA Railway Website");
		homePage.open();
		
		Log.info("Step2 - Login with a valid account");
		homePage.gotoPage(MenuItem.LOGIN);
		generalPage = loginPage.login(account);
		
		Log.info("Step3 - Click on \"Timetable\" tab");
		timeTablePage = homePage.gotoPage(MenuItem.TIMETABLE);
		
		Log.info("Step4 - Click on \"check price\" link of the route from " + depart.getValue() + " to "+ arrive.getValue());
		timeTablePage.checkPriceByStation(depart, arrive);
		
		Log.info("Verify that \"Ticket Price\" page is loaded.");
		Assert.assertEquals(ticketPricePage.getPageTitle(), expectedTicketPageTitle);
		
		Log.info("Verify that Ticket table shows" + expectedTicketTableTitle);
		Assert.assertEquals(ticketPricePage.getTableTitle(), expectedTicketTableTitle);
		
//		Log.info("Verify that Price for each seat displays correctly");
	}
	
	/**
	 * User can book ticket from Timetable
	 */
	@Test
	public void TC15_BookTicketFromTimeTable() {
		String expectedMsg = Constant.BOOK_TICKET_SUCCESS;
		String actualMsg;
		RailwayStation depart = RailwayStation.QUANG_NGAI;
		RailwayStation arrive = RailwayStation.HUE;
		Ticket ticket = new Ticket(DateTimeUtils.getNextDate(1),depart,arrive,SeatType.HARD_BED,5);
		
		Log.info("Pre-condition: an actived account is existing");
		Account account = new Account(Constant.USERNAME, Constant.PASSWORD);
		
		Log.info("TC15 - User can book ticket from Timetable");
		Log.info("Step1 - Navigate to QA Railway Website");
		homePage.open();
		
		Log.info("Step2 - Login with a valid account");
		homePage.gotoPage(MenuItem.LOGIN);
		generalPage = loginPage.login(account);
		
		Log.info("Step3 - Click on \"Timetable\" tab");
		timeTablePage = homePage.gotoPage(MenuItem.TIMETABLE);
		
		Log.info("Step4 - Click on book ticket of route " + depart.getValue() + " to "+ arrive.getValue());
		bookTicketPage = timeTablePage.bookTicketByStation(depart, arrive);
		
		Log.info("Book ticket form is shown with the corrected \"depart from\" and \"Arrive at\"");
		Assert.assertTrue(bookTicketPage.checkTicketStation(depart, arrive), "The form is not displayed as expected");
		
		Log.info("Step5 - Select Depart date = tomorrow");
		bookTicketPage.selectDepartDate(ticket.getDepartDate());
		
		Log.info("Step6 - Select Ticket amount = 5");
		bookTicketPage.setTicketAmount(ticket.getTicketAmount());
		
		Log.info("Step7 - Click on \"Book ticket\" button");
		bookTicketPage.clickSubmitBookTicket();
		
		Log.info("Verify that Message " + expectedMsg + " displays.");
		actualMsg = bookingResultPage.getTitlePage();
		Assert.assertEquals(actualMsg, expectedMsg, "Title is not displayed as expected");
		
		Log.info("Verify that Ticket information display correctly (Depart Date,  Depart Station,  Arrive Station,  Seat Type,  Amount)");
		bookingResultPage.checkTicket(ticket);
	}
	

}
