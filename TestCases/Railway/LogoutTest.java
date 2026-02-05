package Railway;

import org.testng.Assert;
import org.testng.annotations.Test;

import Constant.Constant;
import Enums.MenuItem;
import entity.Account;

public class LogoutTest extends TestBase {
	
	/**
	 * User is redirected to Home page after logging out
	 */
	@Test
	public void TC06() {
		Account account;
		account = new Account(Constant.USERNAME,Constant.PASSWORD);
		
		homePage.open();
		homePage.gotoPage(MenuItem.LOGIN);
		homePage = loginPage.login(account);
		faqPage = homePage.gotoPage(MenuItem.FAQ);
		homePage.gotoPage(MenuItem.LOGOUT);;
		Assert.assertTrue(!homePage.isLogoutDisplayed());
	}

}
