package Railway;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import Constant.Constant;
import Enums.MenuItem;
import entity.Account;

public class LogoutTest extends TestBase {
	private static final Logger Log = LogManager.getLogger(LoginPage.class);
	
	/**
	 * User is redirected to Home page after logging out
	 */
	@Test
	public void TC06_Logout() {
		Account account = new Account(Constant.USERNAME,Constant.PASSWORD);
		
		Log.info("TC06_User is redirected to Home page after logging out");
		Log.info("Step1 - Navigate to QA Railway Website");
		homePage.open();
		
		Log.info("Step2 - Login with valid Email and Password");
		homePage.gotoPage(MenuItem.LOGIN);
		homePage = loginPage.login(account);
		
		Log.info("Step3 - Click on \"FAQ\" tab");
		faqPage = homePage.gotoPage(MenuItem.FAQ);
		
		Log.info("Step4 - Click on \"Log out\" tab");
		homePage.gotoPage(MenuItem.LOGOUT);
		
		Log.info("Error message \"This email address is already in use.\" displays above the form.");
		Assert.assertFalse(homePage.isLogoutDisplayed());
	}

}
