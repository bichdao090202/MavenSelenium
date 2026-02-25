package railway;

import java.time.LocalDate;

import org.testng.Assert;
import org.testng.annotations.Test;

import common.HelperUtil;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import provider.TestDataProvider;

public class BookTicketTest extends TestBase {

	/**
	 * User can book 1 ticket at a time
	 */
	@Test(description = "TC12 - User can book 1 ticket at a time.")
	@Description("Verify that a logged-in user can book exactly one ticket successfully and ticket information is displayed correctly.")
	@Severity(SeverityLevel.CRITICAL)
	public void TC12_BookTicket() {
		Account account = new Account(HelperUtil.randomEmail("@sharklasers.com"), HelperUtil.randomString(),
				HelperUtil.randomNumber(8));
		String expectedMsg = Constant.BOOK_TICKET_SUCCESS;
		Ticket ticket = new Ticket(null, RailwayStation.NHA_TRANG, RailwayStation.HUE,
				SeatType.SOFT_BED_AIR_CONDITIONER, 1);

		log.info("Pre-condition: an actived account is existing.");
		AccountManagementFlow.createAccount(account);
		AccountManagementFlow.activateAccountWithGuerrilla(account);

		log.info("TC12 - User can book 1 ticket at a time.");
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
		ticket.setDepartDate(bookTicketPage.getDepartDate().plusDays(2));
		bookingResultPage = bookTicketPage.bookTicket(ticket);

		log.info("Verify message \"" + expectedMsg + "\" displays.");
		String actualMsg = bookingResultPage.getTitlePage();
		Assert.assertEquals(actualMsg, expectedMsg, "Title is not displayed as expected.");

		log.info(
				"Verify ticket information display correctly (Depart Date, Depart Station,  Arrive Station,  Seat Type,  Amount).");
		softAssert.assertEquals(bookingResultPage.getCellStringByHeader("Depart Station"),
				ticket.getDepartStation().getValue(), "Depart Station is incorrect.");
		softAssert.assertEquals(bookingResultPage.getCellStringByHeader("Arrive Station"),
				ticket.getArrivalStation().getValue(), "Arrive Station is incorrect.");
		softAssert.assertEquals(bookingResultPage.getCellStringByHeader("Seat Type"), ticket.getSeatType().getValue(),
				"Seat type is incorrect.");
		softAssert.assertEquals(bookingResultPage.getCellStringByHeader("Amount"),
				String.valueOf(ticket.getTicketAmount()), "Ticket amount is incorrect.");
		softAssert.assertAll();
	}

	/**
	 * User can book many tickets at a time
	 */
	@Test(description = "TC13 - User can book many tickets at a time.")
	@Description("Verify that a logged-in user can book multiple tickets in one transaction and ticket details are correct.")
	@Severity(SeverityLevel.CRITICAL)
	public void TC13_BookManyTicket() {
		Account account = new Account(HelperUtil.randomEmail("@sharklasers.com"), HelperUtil.randomString(),
				HelperUtil.randomNumber(8));
		String expectedMsg = Constant.BOOK_TICKET_SUCCESS;
		Ticket ticket = new Ticket(null, RailwayStation.NHA_TRANG, RailwayStation.SAI_GON,
				SeatType.SOFT_SEAT_AIR_CONDITIONER, 5);

		log.info("Pre-condition: an actived account is existing.");
		AccountManagementFlow.createAccount(account);
		AccountManagementFlow.activateAccountWithGuerrilla(account);

		log.info("TC13 - User can book many tickets at a time.");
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
		ticket.setDepartDate(bookTicketPage.getDepartDate().plusDays(25));
		bookingResultPage = bookTicketPage.bookTicket(ticket);

		log.info("Verify that Message \"" + expectedMsg + "\" displays.");
		String actualMsg = bookingResultPage.getTitlePage();
		Assert.assertEquals(actualMsg, expectedMsg, "Title is not displayed as expected.");

		log.info(
				"Verify ticket information display correctly (Depart Date, Depart Station,  Arrive Station,  Seat Type,  Amount).");
		softAssert.assertEquals(bookingResultPage.getCellStringByHeader("Depart Station"),
				ticket.getDepartStation().getValue(), "Depart Station is incorrect.");
		softAssert.assertEquals(bookingResultPage.getCellStringByHeader("Arrive Station"),
				ticket.getArrivalStation().getValue(), "Arrive Station is incorrect.");
		softAssert.assertEquals(bookingResultPage.getCellStringByHeader("Seat Type"), ticket.getSeatType().getValue(),
				"Seat type is incorrect.");
		softAssert.assertEquals(bookingResultPage.getCellStringByHeader("Amount"),
				String.valueOf(ticket.getTicketAmount()), "Ticket amount is incorrect.");
		softAssert.assertAll();
	}

	/**
	 * User can check price of ticket from Timetable
	 */
	@Test(description = "TC14 - User can check ticket price from Timetable.", dataProvider = "routePriceData", dataProviderClass = TestDataProvider.class)
	@Description("Verify that ticket prices for each seat type are displayed correctly for a selected route in Timetable.")
	@Severity(SeverityLevel.NORMAL)
	public void TC14_CheckTicketPrice(RoutePrice routePrice) {
		Account account = new Account(HelperUtil.randomEmail("@sharklasers.com"), HelperUtil.randomString(),
				HelperUtil.randomNumber(8));
		String expectedTicketPageTitle = "Ticket Price";
		String expectedTicketTableTitle = String.format(Constant.TICKET_TITLE_TABLE_FORMAT,
				routePrice.getDepart().getValue(), routePrice.getArrive().getValue());

		log.info("Pre-condition: an actived account is existing.");
		AccountManagementFlow.createAccount(account);
		AccountManagementFlow.activateAccountWithGuerrilla(account);

		log.info("TC14 - User can check price of ticket from Timetable.");
		log.info("Step1 - Navigate to QA Railway Website");
		homePage.open();

		log.info("Step2 - Login with a valid account");
		homePage.gotoPage(MenuItem.LOGIN);
		generalPage = loginPage.login(account);

		log.info("Step3 - Click on \"Timetable\" tab");
		timeTablePage = homePage.gotoPage(MenuItem.TIMETABLE);

		log.info("Step4 - Click on \"check price\" link of the route from " + routePrice.getDepart().getValue() + " to "
				+ routePrice.getArrive().getValue());
		timeTablePage.checkPriceByStation(routePrice.getDepart(), routePrice.getArrive());

		log.info("Verify \"Ticket Price\" page is loaded.");
		Assert.assertEquals(ticketPricePage.getPageTitle(), expectedTicketPageTitle);

		log.info("Verify Ticket table shows" + expectedTicketTableTitle);
		Assert.assertEquals(ticketPricePage.getTableTitle(), expectedTicketTableTitle);

		log.info("Verify price for each seat displays correctly.");
		log.info("Expected list price: " + routePrice.getPrices());
		log.info("Actual list price: " + ticketPricePage.getSeatPrices());
		Assert.assertEquals(ticketPricePage.getSeatPrices(), routePrice.getPrices());
	}

	/**
	 * User can book ticket from Timetable
	 */
	@Test(description = "TC15 - User can book ticket from Timetable.")
	@Description("Verify that a user can navigate from Timetable to Book Ticket page with correct stations and complete booking successfully.")
	@Severity(SeverityLevel.CRITICAL)
	public void TC15_BookTicketFromTimeTable() {
		Account account = new Account(HelperUtil.randomEmail("@sharklasers.com"), HelperUtil.randomString(),
				HelperUtil.randomNumber(8));
		String expectedMsg = Constant.BOOK_TICKET_SUCCESS;
		RailwayStation depart = RailwayStation.QUANG_NGAI;
		RailwayStation arrive = RailwayStation.HUE;
		Ticket ticket = new Ticket(LocalDate.now().plusDays(1), depart, arrive, null, 5);

		log.info("Pre-condition: an actived account is existing");
		AccountManagementFlow.createAccount(account);
		AccountManagementFlow.activateAccountWithGuerrilla(account);

		log.info("TC15 - User can book ticket from Timetable");
		log.info("Step1 - Navigate to QA Railway Website");
		homePage.open();

		log.info("Step2 - Login with a valid account");
		homePage.gotoPage(MenuItem.LOGIN);
		generalPage = loginPage.login(account);

		log.info("Step3 - Click on \"Timetable\" tab");
		timeTablePage = homePage.gotoPage(MenuItem.TIMETABLE);

		log.info("Step4 - Click on book ticket of route " + depart.getValue() + " to " + arrive.getValue());
		bookTicketPage = timeTablePage.bookTicketByStation(depart, arrive);

		log.info("Verify book ticket form is shown with the corrected \"depart from\" and \"Arrive at\"");
		Assert.assertEquals(bookTicketPage.getDepartStaion(), depart,
				"The depart station is not displayed as expected.");
		Assert.assertEquals(bookTicketPage.getArriveStation(), arrive,
				"The arrive station is not displayed as expected.");

		log.info("Step5 - Select Depart date = tomorrow");
		log.info("Step6 - Select Ticket amount = 5");
		log.info("Step7 - Click on \"Book ticket\" button");
		ticket.setSeatType(bookTicketPage.getCurrentSeatType());
		bookTicketPage.selectDepartDate(ticket.getDepartDate());
		bookTicketPage.setTicketAmount(ticket.getTicketAmount());
		bookTicketPage.clickSubmitBookTicket();

		log.info("Verify that Message " + expectedMsg + " displays.");
		String actualMsg = bookingResultPage.getTitlePage();
		Assert.assertEquals(actualMsg, expectedMsg, "Title is not displayed as expected");

		log.info(
				"Verify ticket information display correctly (Depart Date, Depart Station,  Arrive Station,  Seat Type,  Amount).");
		softAssert.assertEquals(bookingResultPage.getCellStringByHeader("Depart Station"),
				ticket.getDepartStation().getValue(), "Depart Station is incorrect.");
		softAssert.assertEquals(bookingResultPage.getCellStringByHeader("Arrive Station"),
				ticket.getArrivalStation().getValue(), "Arrive Station is incorrect.");
		softAssert.assertEquals(bookingResultPage.getCellStringByHeader("Seat Type"), ticket.getSeatType().getValue(),
				"Seat type is incorrect.");
		softAssert.assertEquals(bookingResultPage.getCellStringByHeader("Amount"),
				String.valueOf(ticket.getTicketAmount()), "Ticket amount is incorrect.");
		softAssert.assertAll();
	}

	/**
	 * User can cancel a ticket
	 */
	@Test(description = "TC16 - User can cancel a booked ticket.")
	@Description("Verify that a user can cancel an existing ticket and the canceled ticket is removed from My Ticket page.")
	@Severity(SeverityLevel.CRITICAL)
	public void TC16_CancelTicket() {
		Account account = new Account(HelperUtil.randomEmail("@sharklasers.com"), HelperUtil.randomString(),
				HelperUtil.randomNumber(8));
		RailwayStation depart = RailwayStation.NHA_TRANG;
		RailwayStation arrive = RailwayStation.PHAN_THIET;
		Ticket ticket = new Ticket(LocalDate.now().plusDays(5), depart, arrive, SeatType.HARD_BED, 1);

		log.info("Pre-condition: an actived account is existing");
		AccountManagementFlow.createAccount(account);
		AccountManagementFlow.activateAccountWithGuerrilla(account);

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
