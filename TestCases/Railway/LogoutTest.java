package Railway;

import org.testng.Assert;
import org.testng.annotations.Test;

import Constant.Constant;
import entity.Account;

public class LogoutTest extends TestBase {
	
	/**
	 * User is redirected to Home page after logging out
	 */
	@Test
	public void TC06() {
		HomePage homePage;
		LoginPage loginPage;
		Account account;
		
		homePage = new HomePage();
		homePage.open();
		loginPage = homePage.gotoLoginPage();
		account = new Account(Constant.USERNAME,Constant.PASSWORD);
		homePage = loginPage.login(account);
		homePage.gotoFAQPage();
		homePage.logout();
		
		Assert.assertTrue(!homePage.isLogoutDisplayed());
	}

}
