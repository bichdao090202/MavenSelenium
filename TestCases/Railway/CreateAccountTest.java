package Railway;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import Common.BrowserUtils;
import Common.HelperUtil;
import Constant.Constant;
import Enums.MenuItem;
import FakeEmail.FakeEmailPage;
import entity.Account;

public class CreateAccountTest extends TestBase {
	private static final Logger Log = LogManager.getLogger(LoginPage.class);

	/**
	 * User can't create account with an already in-use email
	 */
	@Test
	public void TC07_createAccountWithInUseEmail() {
		String pid = HelperUtil.randomNumber(8);
		Account account = new Account(Constant.USERNAME, Constant.PASSWORD, pid);
		String actualMsg;
		String expectedMsg = Constant.MSG_REGISTER_FAILED_EMAIL_USED;

		Log.info("TC07 - User can't create account with an already in-use email");
		Log.info("Step1 - Navigate to QA Railway Website");
		homePage.open();

		Log.info("Step2 -  Click on \"Register\" tab");
		homePage.gotoPage(MenuItem.REGISTER);

		Log.info("Step3 - Enter information of the created account in Pre-condition");
		Log.info("Step4 - Click on \"Register\" button");
		registerPage.createAccount(account);

		Log.info("Verify that error message " + expectedMsg + " displays above the form.");
		actualMsg = registerPage.getFormRegisterErrorMessage();
		Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Error message is not displayed as expected");
	}

	/**
	 * User can't create account while password and PID fields are empty
	 */
	@Test
	public void TC08_CreateAccountWithEmptyPasswordAndPID() {
		Account account = new Account(HelperUtil.randomEmail(), "", "");
		String actualFormErrorMsg;
		String expectedFormErrorMsg = Constant.MSG_REGISTER_FAILED;
		String actualPassworErrorMsg;
		String expectedPassworErrorMsg = Constant.MSG_PASSWORD_FIELD;
		String actualPidErrorMsg;
		String expectedPidErrorMsg = Constant.MSG_PID_FIELD;

		Log.info("TC08 - User can't create account while password and PID fields are empty");
		Log.info("Step1 - Navigate to QA Railway Website");
		homePage.open();

		Log.info("Step2 -  Click on \"Register\" tab");
		homePage.gotoPage(MenuItem.REGISTER);

		Log.info("Step3 - Enter valid email address and leave other fields empty");
		Log.info("Step4 - Click on \"Register\" button");
		registerPage.createAccount(account);

		Log.info("Verify that message " + expectedFormErrorMsg + " appears above the form");
		actualFormErrorMsg = registerPage.getFormRegisterErrorMessage();
		Assert.assertEquals(actualFormErrorMsg.trim(), expectedFormErrorMsg.trim(),
				"Form error message is not displayed as expected");

		Log.info("Verify that next to password fields, error message " + expectedPassworErrorMsg + " displays.");
		actualPassworErrorMsg = registerPage.getPasswordRegisterErrorMessage();
		Assert.assertEquals(actualPassworErrorMsg.trim(), expectedPassworErrorMsg.trim(),
				"Password error message is not displayed as expected");

		Log.info("Verify that next to PID fields, error message " + expectedPidErrorMsg + " displays.");
		actualPidErrorMsg = registerPage.getPidRegisterErrorMessage();
		Assert.assertEquals(actualPidErrorMsg.trim(), expectedPidErrorMsg.trim(),
				"Pid error message is not displayed as expected");
	}

	/**
	 * User create and activate account
	 */
	@Test
	public void TC09_CreateAndActiveAccount() {
		String password = HelperUtil.randomString();
		String pid = HelperUtil.randomNumber(8);
		String actualMsg;
		String expectedMsg = Constant.MSG_REGISTER_THANK_YOU;
		
		FakeEmailPage fakeEmailPage = homePage.gotoFakeEmailPage(Constant.FAKE_EMAIL_WEB_URL);
		String fakeEmail = fakeEmailPage.getFakeEmail();
		Account account = new Account(fakeEmail, password, pid);
		System.out.println(account);

		Log.info("TC09 - User create and activate account");
		Log.info("Step1 - Navigate to QA Railway Website");
		try {
			Thread.sleep(Duration.ofSeconds(3));
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		homePage.open();
//		WaitUtils.waitForPageLoad(10);

		Log.info("Step2 - Click on \"Register\"");
		homePage.gotoPage(MenuItem.REGISTER);

		Log.info("Step3 - Enter valid information into all fields");
		Log.info("Step4 - Click on \"Register\" button");
		registerPage.createAccount(account);

		Log.info("Verify that message " + expectedMsg + " is shown");
		actualMsg = registerPage.getThankYouMessage();
		Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Thank you message is not displayed as expected");

		Log.info("Step5 - Get email information (webmail address, mailbox and password) and navigate to that webmail");
		fakeEmailPage = homePage.gotoFakeEmailPage(Constant.FAKE_EMAIL_WEB_URL);

		Log.info("Step6 - Login to the mailbox");
		Log.info("Step7 - Open email with subject containing \"Please confirm your account\"  and the email of the new account at step 3");
		Log.info("Step8 - Click on the activate link");
		fakeEmailPage.clickConfirmEmail(fakeEmail);
		
		Log.info("Redirect to Railways page and message " + Constant.MSG_REGISTER_SUCCESS + " is shown.");
		BrowserUtils.switchToLatestWindow();
		actualMsg = registerPage.getSuccessMessage();
		expectedMsg = Constant.MSG_REGISTER_SUCCESS;
		Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Success message is not displayed as expected");
	}
	
}
