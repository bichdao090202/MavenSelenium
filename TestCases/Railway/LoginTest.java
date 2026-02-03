package Railway;

import org.testng.Assert;
import org.testng.annotations.Test;

import Constant.Constant;



public class LoginTest extends GeneralTest {
	
	@Test
	public void TC01() {
		HomePage homePage = new HomePage();
		homePage.open();
		LoginPage loginPage = homePage.gotoLoginPage();
		
		Assert.assertTrue(loginPage.login(Constant.USERNAME, Constant.PASSWORD).isLogoutDisplayed());
//		String actualMsg = loginPage.login(Constant.USERNAME, Constant.PASSWORD).getWelcomeMessage();
//		String expectedMsg = "Welcome " + Constant.USERNAME;
//		Assert.assertEquals(actualMsg, expectedMsg, "Welcome message is not displayed as expected");
		
	}

}
