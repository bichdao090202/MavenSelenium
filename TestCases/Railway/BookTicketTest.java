package railway;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import common.DateTimeUtils;
import common.HelperUtil;
import loader.RoutePriceLoader;
import reader.DataReader;
import reader.ExcelDataReader;

public class BookTicketTest extends TestBase {

	/**
	 * User can book 1 ticket at a time
	 */
	@Test
	public void TC12_BookTicket() {
		Account account = new Account(HelperUtil.randomEmail("@sharklasers.com"), HelperUtil.randomString(), HelperUtil.randomNumber(8));
		String expectedMsg  = Constant.BOOK_TICKET_SUCCESS;
		Ticket ticket = new Ticket(DateTimeUtils.getNextDate(2),RailwayStation.NHA_TRANG, RailwayStation.HUE, SeatType.SOFT_BED_AIR_CONDITIONER, 1);

		log.info("Pre-condition: an actived account is existing");
		CreateAndActiveAccountFlow.createAndActivateAccount(account);
		
		log.info("TC12 - User can book 1 ticket at a time");
		log.info("Step1 - Navigate to QA Railway Website");
		homePage.open();
		
		log.info("Step2 - Login with a valid account");
		homePage.gotoPage(MenuItem.LOGIN);
		generalPage = loginPage.login(account);
		
		log.info("Step3 - Click on \"Book ticket\" tab");
		bookTicketPage = homePage.gotoPage(MenuItem.BOOK_TICKET);
		
		log.info("Step4 - Select the next 2 days from \"Depart date\"");
		log.info("Step5 - Select Depart from \"Nha Trang\" and Arrive at \"Huế\"");
		log.info("Step6 - Select \"Soft bed with air conditioner\" for \"Seat type\"");
		log.info("Step7 - Select \"1\" for \"Ticket amount\"");
		log.info("Step8 - Click on \"Book ticket\" button");
		bookingResultPage = bookTicketPage.bookTicket(ticket);

		log.info("Verify that Message " + expectedMsg + " displays.");
		String actualMsg = bookingResultPage.getTitlePage();
		Assert.assertEquals(actualMsg, expectedMsg, "Title is not displayed as expected");
		
		log.info("Verify that Ticket information display correctly (Depart Date,  Depart Station,  Arrive Station,  Seat Type,  Amount)");
		bookingResultPage.checkTicket(ticket);
	}
	
	/**
	 * User can book many tickets at a time
	 */
	@Test
	public void TC13_BookManyTicket() {
		Account account = new Account(HelperUtil.randomEmail("@sharklasers.com"), HelperUtil.randomString(), HelperUtil.randomNumber(8));
		String expectedMsg  = Constant.BOOK_TICKET_SUCCESS;
		Ticket ticket = new Ticket(DateTimeUtils.getNextDate(25),RailwayStation.NHA_TRANG, RailwayStation.SAI_GON, SeatType.SOFT_SEAT_AIR_CONDITIONER, 5);

		log.info("Pre-condition: an actived account is existing");
		CreateAndActiveAccountFlow.createAndActivateAccount(account);
		
		log.info("TC13 - User can book many tickets at a time");
		log.info("Step1 - Navigate to QA Railway Website");
		homePage.open();
		
		log.info("Step2 - Login with a valid account");
		homePage.gotoPage(MenuItem.LOGIN);
		generalPage = loginPage.login(account);
		
		log.info("Step3 - Click on \"Book ticket\" tab");
		bookTicketPage = homePage.gotoPage(MenuItem.BOOK_TICKET);
		
		log.info("Step4 - Select the next 25 days from \"Depart date\"");
		log.info("Step5 - Select \"Nha Trang\" for \"Depart from\" and \"Sài Gòn\" for \"Arrive at\".");
		log.info("Step6 - Select \"Soft seat with air conditioner\" for \"Seat type\"");
		log.info("Step7 - Select \"5\" for \"Ticket amount\"");
		log.info("Step8 - Click on \"Book ticket\" button");
		bookingResultPage = bookTicketPage.bookTicket(ticket);

		log.info("Verify that Message " + expectedMsg + " displays.");
		String actualMsg = bookingResultPage.getTitlePage();
		Assert.assertEquals(actualMsg, expectedMsg, "Title is not displayed as expected");
		
		log.info("Verify that Ticket information display correctly (Depart Date,  Depart Station,  Arrive Station,  Seat Type,  Amount)");
		bookingResultPage.checkTicket(ticket);
	}
	
	/**
	 * User can check price of ticket from Timetable
	 */
	@Test
	public void TC14_CheckTicketPrice() {
		Account account = new Account(HelperUtil.randomEmail("@sharklasers.com"), HelperUtil.randomString(), HelperUtil.randomNumber(8));
		String expectedTicketPageTitle = "Ticket Price";
		RailwayStation depart = RailwayStation.DA_NANG;
		RailwayStation arrive = RailwayStation.SAI_GON;
		String expectedTicketTableTitle = String.format(Constant.TICKET_TITLE_TABLE_FORMAT, depart.getValue(), arrive.getValue());
		DataReader reader = new ExcelDataReader();
		List<RoutePrice> routePrices = RoutePriceLoader.load(reader, "TestData.xlsx", "Testcase14");
		RoutePrice routePrice = routePrices.get(0);
		
		log.info("Pre-condition: an actived account is existing");
//		CreateAndActiveAccountFlow.createAndActivateAccount(account);
		account = new Account(Constant.USERNAME, Constant.PASSWORD, "");
		
		log.info("TC14 - User can check price of ticket from Timetable");
		log.info("Step1 - Navigate to QA Railway Website");
		homePage.open();
		
		log.info("Step2 - Login with a valid account");
		homePage.gotoPage(MenuItem.LOGIN);
		generalPage = loginPage.login(account);
		
		log.info("Step3 - Click on \"Timetable\" tab");
		timeTablePage = homePage.gotoPage(MenuItem.TIMETABLE);
		
		log.info("Step4 - Click on \"check price\" link of the route from " + depart.getValue() + " to "+ arrive.getValue());
		timeTablePage.checkPriceByStation(depart, arrive);
		
		log.info("Verify that \"Ticket Price\" page is loaded.");
		Assert.assertEquals(ticketPricePage.getPageTitle(), expectedTicketPageTitle);
		
		log.info("Verify that Ticket table shows" + expectedTicketTableTitle);
		Assert.assertEquals(ticketPricePage.getTableTitle(), expectedTicketTableTitle);
		
		log.info("Verify that Price for each seat displays correctly");
		log.info("Expected list price: " + routePrice.getPrices());
		log.info("Actual list price: " + ticketPricePage.getSeatPrices());
		Assert.assertEquals(routePrice.getPrices(), ticketPricePage.getSeatPrices());
	}
	
	/**
	 * User can book ticket from Timetable
	 */
	@Test
	public void TC15_BookTicketFromTimeTable() {
		Account account = new Account(HelperUtil.randomEmail("@sharklasers.com"), HelperUtil.randomString(), HelperUtil.randomNumber(8));
		String expectedMsg = Constant.BOOK_TICKET_SUCCESS;
		RailwayStation depart = RailwayStation.QUANG_NGAI;
		RailwayStation arrive = RailwayStation.HUE;
		Ticket ticket = new Ticket(DateTimeUtils.getNextDate(1),depart,arrive,SeatType.HARD_BED,5);
		
		log.info("Pre-condition: an actived account is existing");
		CreateAndActiveAccountFlow.createAndActivateAccount(account);
		
		log.info("TC15 - User can book ticket from Timetable");
		log.info("Step1 - Navigate to QA Railway Website");
		homePage.open();
		
		log.info("Step2 - Login with a valid account");
		homePage.gotoPage(MenuItem.LOGIN);
		generalPage = loginPage.login(account);
		
		log.info("Step3 - Click on \"Timetable\" tab");
		timeTablePage = homePage.gotoPage(MenuItem.TIMETABLE);
		
		log.info("Step4 - Click on book ticket of route " + depart.getValue() + " to "+ arrive.getValue());
		bookTicketPage = timeTablePage.bookTicketByStation(depart, arrive);
		
		log.info("Verify that Book ticket form is shown with the corrected \"depart from\" and \"Arrive at\"");
		Assert.assertTrue(bookTicketPage.checkTicketStation(depart, arrive), "The form is not displayed as expected");
		
		log.info("Step5 - Select Depart date = tomorrow");
		log.info("Step6 - Select Ticket amount = 5");
		log.info("Step7 - Click on \"Book ticket\" button");
		bookTicketPage.bookTicket(ticket);
		
		log.info("Verify that Message " + expectedMsg + " displays.");
		String actualMsg = bookingResultPage.getTitlePage();
		Assert.assertEquals(actualMsg, expectedMsg, "Title is not displayed as expected");
		
		log.info("Verify that Ticket information display correctly (Depart Date,  Depart Station,  Arrive Station,  Seat Type,  Amount)");
		bookingResultPage.checkTicket(ticket);
	}
	
	/**
	 * User can cancel a ticket
	 */
	@Test
	public void TC16_CancelTicket() {
		Account account = new Account(HelperUtil.randomEmail("@sharklasers.com"), HelperUtil.randomString(), HelperUtil.randomNumber(8));
		RailwayStation depart = RailwayStation.QUANG_NGAI;
		RailwayStation arrive = RailwayStation.HUE;
		Ticket ticket = new Ticket(DateTimeUtils.getNextDate(4),depart,arrive,SeatType.HARD_BED,1);
		
		log.info("Pre-condition: an actived account is existing");
		CreateAndActiveAccountFlow.createAndActivateAccount(account);
		
		log.info("TC16 - User can book ticket from Timetable");
		log.info("Step1 - Navigate to QA Railway Website");
		homePage.open();
		
		log.info("Step2 - Login with a valid account");
		homePage.gotoPage(MenuItem.LOGIN);
		generalPage = loginPage.login(account);
		
		log.info("Step3 - Book a ticket");
		bookTicketPage = homePage.gotoPage(MenuItem.BOOK_TICKET);
		bookingResultPage = bookTicketPage.bookTicket(ticket);
		
		log.info("Step4 - Click on \"My ticket\" tab");
		myTicketPage = homePage.gotoPage(MenuItem.MY_TICKET);
		
		log.info("Step5 - Click on \"Cancel\" button of ticket which user want to cancel.");
		log.info("Step6 - Click on \"OK\" button on Confirmation message \"Are you sure?\"");
		myTicketPage.cancelTicket(ticket);
		
		log.info("Verify The canceled ticket is disappeared.");
		Assert.assertFalse(myTicketPage.isTicketDisplayed(ticket), "Ticket is still displayed");
	}
	
}
