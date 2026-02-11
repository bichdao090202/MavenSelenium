package railway;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTest extends TestBase {
	
	/**
	 * User is redirected to Home page after logging out
	 */
	@Test()
	public void TC06_Logout() {
		Account account = new Account(Constant.USERNAME,Constant.PASSWORD);
		
		log.info("TC06_User is redirected to Home page after logging out");
		log.info("Step1 - Navigate to QA Railway Website");
		homePage.open();
		
		log.info("Step2 - Login with valid Email and Password");
		homePage.gotoPage(MenuItem.LOGIN);
		homePage = loginPage.login(account);
		
		log.info("Step3 - Click on \"FAQ\" tab");
		faqPage = homePage.gotoPage(MenuItem.FAQ);
		
		log.info("Step4 - Click on \"Log out\" tab");
		homePage.gotoPage(MenuItem.LOGOUT);
		
		log.info("Verify Home page displays");
		Assert.assertTrue(homePage.isHomePage(), "Home page does not display");
		
		log.info("Verify Home page displays. Log out\" tab is disappeared.");
		Assert.assertFalse(homePage.isLogoutDisplayed(), "Log out tab is still disappeared.");
	}

}
