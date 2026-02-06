package Railway;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import Common.HelperUtil;
import Constant.Constant;
import Enums.MenuItem;
import entity.Account;

public class LoginTest extends TestBase {
	private static final Logger Log = LogManager.getLogger(LoginPage.class);

	/**
	 * User can log into Railway with valid username and password
	 */
	@Test
	public void TC01_LoginWithValidUsernameAndPassword() {
		Account account = new Account(Constant.USERNAME, Constant.PASSWORD);;
		String actualMsg;
		String expectedMsg  = String.format(Constant.MSG_WELCOME_USER, Constant.USERNAME);
		GeneralPage generalPage;
		boolean isHomePage;

		Log.info("TC01 - User can log into Railway with valid username and password");
		Log.info("Step1 - Navigate to QA Railway Website");
		homePage.open();
		
		Log.info("Step2 - Click on \"Login\" tab");
		homePage.gotoPage(MenuItem.LOGIN);
		
		Log.info("Step3 - Enter valid Email and Password");
		Log.info("Step4 - Click on \"Login\" button");
		generalPage = loginPage.login(account);

		Log.info("Verify that user is logged into Railway. Welcome user message is displayed.");
		isHomePage = (generalPage instanceof HomePage);
		Assert.assertTrue(isHomePage, "User log into Railway failed");
		Log.info("Home page displays success");
		actualMsg = loginPage.login(account).getWelcomeMessage();
		Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Welcome message is not displayed as expected");
	}

	/**
	 * User cannot login with blank "Username" textbox
	 */
	@Test
	public void TC02_LoginWithBlankUsername() {
		Account account = new Account("", Constant.PASSWORD);
		String actualMsg;
		String expectedMsg = Constant.MSG_PROBLEM_WITH_LOGIN;

		Log.info("TC02_User cannot login with blank \"Username\" textbox");
		Log.info("Step1 - Navigate to QA Railway Website");
		homePage.open();
		
		Log.info("Step2 - Click on \"Login\" tab");
		homePage.gotoPage(MenuItem.LOGIN);
		
		Log.info(
				"Step3 - User doesn't type any words into \"Username\" textbox but enter valid information into \"Password\" textbox ");
		Log.info("Step4 - Click on \"Login\" button");
		loginPage.login(account);

		Log.info("Verify that user can't login and message " + expectedMsg + " appears.");
		actualMsg = loginPage.getLoginErrorMessage();
		Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Error message is not displayed as expected");
	}

	/**
	 * User cannot log into Railway with invalid password
	 */
	@Test
	public void TC03_LoginWithInvalidPassword() {
		Account account = new Account(Constant.USERNAME, "gh");;
		String actualMsg;
		String expectedMsg = Constant.MSG_PROBLEM_WITH_LOGIN;;

		Log.info("TC03_User cannot log into Railway with invalid password ");
		Log.info("Step1 - Navigate to QA Railway Website");
		homePage.open();
		
		Log.info("Step2 - Click on \"Login\" tab");
		homePage.gotoPage(MenuItem.LOGIN);
		
		Log.info("Step3 - Enter valid Email and invalid Password");
		Log.info("Step4 - Click on \"Login\" button");
		loginPage.login(account);

		Log.info("Verify that error message " + expectedMsg + " is displayed.");
		actualMsg = loginPage.getLoginErrorMessage();
		Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Error message is not displayed as expected");
	}

	/**
	 * System shows message when user enters wrong password many times
	 */
	@Test
	public void TC04_LoginWithWrongPasswordManyTimes() {
		Account account = new Account(Constant.USERNAME, "gh");
		String expectedMsg = Constant.MSG_INVALID_USERNAME_PASSWORD;
		String actualMsg;

		Log.info("TC04_System shows message when user enters wrong password many times");
		Log.info("Step1 - Navigate to QA Railway Website");
		homePage.open();
		
		Log.info("Step2 - Click on \"Login\" tab");
		homePage.gotoPage(MenuItem.LOGIN);
		
		Log.info("Step3 - Enter valid Email and invalid Password");
		Log.info("Step4 - Click on \"Login\" button");
		loginPage.login(account);

		Log.info("Verify that " + expectedMsg + " is shown");
		actualMsg = loginPage.getLoginErrorMessage();
		Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Error message is not displayed as expected");

		Log.info("Step5 - Repeat step 3 and 4 three more times");
		for (int i = 0; i <= 3; i++) {
			loginPage.login(account);
		}

		Log.info("Verify that user can't login and message " + Constant.MSG_RUN_OUT_OF_TRY_LOGIN + " appears.");
		actualMsg = loginPage.getLoginErrorMessage();
		expectedMsg = Constant.MSG_RUN_OUT_OF_TRY_LOGIN;
		Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Error message is not displayed as expected");
	}

	/**
	 * User can't login with an account hasn't been activated
	 */
	@Test
	public void TC05_LoginWithUnactiveAccount() {
		String actualMsg;
		String expectedMsg = Constant.MSG_INVALID_USERNAME_PASSWORD;
		String unActiveEmail = "zskolgxt@sharklasers.com";
		String unActivePassword = HelperUtil.randomString();
		Account account = new Account(unActiveEmail, unActivePassword);
		
		Log.info("TC05_User can't login with an account hasn't been activated");
		Log.info("Step1 - Navigate to QA Railway Website");
		homePage.open();
		
		Log.info("Step2 - Click on \"Login\" tab");
		homePage.gotoPage(MenuItem.LOGIN);
		
		Log.info("Step3 - Enter username and password of account hasn't been activated.");
		Log.info("Step4 - Click on \"Login\" button");
		loginPage.login(account);

		Log.info("Verify that user can't login and message " + expectedMsg + " appears.");
		actualMsg = loginPage.getLoginErrorMessage();
		Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Error message is not displayed as expected");
	}
}
