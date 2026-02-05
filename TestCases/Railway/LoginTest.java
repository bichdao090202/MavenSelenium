package Railway;

import org.testng.Assert;
import org.testng.annotations.Test;

import Constant.Constant;
import entity.Account;



public class LoginTest extends TestBase {
	
	/**
	 * User can log into Railway with valid username and password
	 */
	@Test
	public void TC01() {
		HomePage homePage;
		LoginPage loginPage;
		Account account;
		String actualMsg;
		String expectedMsg;
		
		homePage = new HomePage();
		homePage.open();
		loginPage = homePage.gotoLoginPage();
		account = new Account(Constant.USERNAME,Constant.PASSWORD);
		
		actualMsg = loginPage.login(account).getWelcomeMessage();
		expectedMsg = "Welcome " + Constant.USERNAME;
		Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Welcome message is not displayed as expected");
	}
	
	/**
	 * User cannot login with blank "Username" textbox
	 */
	@Test
	public void TC02() {
		HomePage homePage;
		LoginPage loginPage;
		Account account;
		String actualMsg;
		String expectedMsg;
		
		homePage = new HomePage();
		homePage.open();
		loginPage = homePage.gotoLoginPage();
		account = new Account("",Constant.PASSWORD);
		loginPage.login(account);
		
		actualMsg = loginPage.getLoginErrorMessage();
		expectedMsg = "There was a problem with your login and/or errors exist in your form.";
		Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Error message is not displayed as expected");
	}
	
	/**
	 * User cannot log into Railway with invalid password 
	 */
	@Test
	public void TC03() {
		HomePage homePage;
		LoginPage loginPage;
		Account account;
		String actualMsg;
		String expectedMsg;
		
		homePage = new HomePage();
		homePage.open();
		loginPage = homePage.gotoLoginPage();
		account = new Account(Constant.USERNAME,"gh");
		loginPage.login(account);
		
		actualMsg = loginPage.getLoginErrorMessage();
		expectedMsg = "There was a problem with your login and/or errors exist in your form.";
		Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Error message is not displayed as expected");
	}
	
	/**
	 * System shows message when user enters wrong password many times
	 */
	@Test
	public void TC04() {
		HomePage homePage;
		LoginPage loginPage;
		Account account;
		String actualMsg;
		String expectedMsg;
		
		homePage = new HomePage();
		homePage.open();
		loginPage = homePage.gotoLoginPage();
		account = new Account(Constant.USERNAME,"gh");
		loginPage.login(account);
		
		actualMsg = loginPage.getLoginErrorMessage();
		expectedMsg = "Invalid username or password. Please try again.";
		Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Error message is not displayed as expected");
		
		for (int i = 0; i <= 3; i++) {
			loginPage.login(account);
		}
		
		actualMsg = loginPage.getLblLoginErrorMessage().getText();
		expectedMsg = "You have used 4 out of 5 login attempts. After all 5 have been used, you will be unable to login for 15 minutes.";
		Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Error message is not displayed as expected");
	}
	
	/**
	 * User can't login with an account hasn't been activated
	 */
	@Test
	public void TC05() {
		HomePage homePage;
		LoginPage loginPage;
		Account account;
		String actualMsg;
		String expectedMsg;
		String unActiveEmail = "zskolgxt@sharklasers.com";
		String unActivePassword = "12345678";
		
		homePage = new HomePage();
		homePage.open();
		loginPage = homePage.gotoLoginPage();
		account = new Account(unActiveEmail,unActivePassword);
		loginPage.login(account);
		
		actualMsg = loginPage.getLoginErrorMessage();
		expectedMsg = "Invalid username or password. Please try again.";
		Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Error message is not displayed as expected");
	}
	
}
