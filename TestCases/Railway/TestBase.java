package railway;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import guerrillaemail.GuerrillaEmailPage;
import railway.BookTicketPage;
import railway.BookingResultPage;
import railway.Constant;
import railway.FAQPage;
import railway.GeneralPage;
import railway.HomePage;
import railway.LoginPage;
import railway.RegisterPage;
import railway.ResetPasswordPage;
import railway.SetPasswordPage;
import railway.TicketPriceDetailPage;
import railway.TicketPricePage;
import railway.TimeTablePage;

public abstract class TestBase {
	protected static final Logger log = LogManager.getLogger(TestBase.class);
	GuerrillaEmailPage fakeEmailPage = new GuerrillaEmailPage();
	FAQPage faqPage = new FAQPage();
	HomePage homePage = new HomePage();
	LoginPage loginPage = new LoginPage();
	RegisterPage registerPage = new RegisterPage();
	ResetPasswordPage resetPasswordPage = new ResetPasswordPage();
	SetPasswordPage setPasswordPage = new SetPasswordPage();
	BookTicketPage bookTicketPage = new BookTicketPage();
	TicketPricePage ticketPricePage = new TicketPricePage();
	TicketPriceDetailPage ticketPriceDetailPage = new TicketPriceDetailPage();
	BookingResultPage bookingResultPage = new BookingResultPage();
	TimeTablePage timeTablePage = new TimeTablePage();
	GeneralPage generalPage = new GeneralPage() {
	};
	
	@BeforeMethod
	public void beforeMethod() {
		Constant.WEBDRIVER = new ChromeDriver();
		Constant.WEBDRIVER.manage().window().maximize();
	}
	
	@AfterMethod
	public void afterMethod() {
		Constant.WEBDRIVER.quit();
	}

}
