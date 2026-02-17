package railwayy;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.asserts.SoftAssert;

import guerrillaemail.GuerrillaEmailPage;
import railway.Constant;
import railwayy.BookTicketPage;
import railwayy.BookingResultPage;
import railwayy.FAQPage;
import railwayy.GeneralPage;
import railwayy.HomePage;
import railwayy.LoginPage;
import railwayy.MyTicketPage;
import railwayy.RegisterPage;
import railwayy.ResetPasswordPage;
import railwayy.SetPasswordPage;
import railwayy.TicketPriceDetailPage;
import railwayy.TicketPricePage;
import railwayy.TimeTablePage;

public abstract class TestBase {
	protected static final Logger log = LogManager.getLogger(TestBase.class);
	SoftAssert softAssert = new SoftAssert();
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
	MyTicketPage myTicketPage = new MyTicketPage();
	GeneralPage generalPage = new GeneralPage() {
	};
	
	@Parameters("browser")
    @BeforeMethod
    public void beforeMethod(@Optional("chrome") String browser) {
		if (browser.equals("chrome"))
			Constant.WEBDRIVER = new ChromeDriver();
		if (browser.equals("firefox"))
			Constant.WEBDRIVER = new FirefoxDriver();
		Constant.WEBDRIVER.manage().window().maximize();
	}
	
	@AfterMethod
	public void afterMethod() {
//		Constant.WEBDRIVER.quit();
	}

}
