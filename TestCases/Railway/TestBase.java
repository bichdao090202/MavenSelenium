package Railway;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import Constant.Constant;
import FakeEmail.FakeEmailPage;

public abstract class TestBase {
	FakeEmailPage fakeEmailPage = new FakeEmailPage();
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
//		Constant.WEBDRIVER = new ChromeDriver();
//		Constant.WEBDRIVER.manage().window().maximize();
	}
	
	@AfterMethod
	public void afterMethod() {
//		Constant.WEBDRIVER.quit();
	}

}
