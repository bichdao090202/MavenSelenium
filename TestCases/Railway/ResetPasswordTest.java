package Railway;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import Common.BrowserUtils;
import Common.HelperUtil;
import Constant.Constant;
import Enums.MenuItem;
import entity.Account;

public class ResetPasswordTest extends TestBase {
	private static final Logger Log = LogManager.getLogger(LoginPage.class);

	/**
	 * User create and activate account
	 */
	@Test
	public void TC10() {
		String password = HelperUtil.randomString();
		String pid = HelperUtil.randomNumber(8);
		String email = HelperUtil.randomEmail("@sharklasers.com");
		Account account = new Account(email, password, pid);
		String newPassword = HelperUtil.randomNumber(8);
//		Account account = new Account("830315f1@sharklasers.com","2ef821df","49295105");
		System.out.println(account);
		System.out.println(newPassword);
		String actualMsg;
		String expectedMsg = Constant.MSG_RESET_PASSWORD_ERROR;
		String expectedResetPasswordToken;
		String actualResetPasswordToken;
		
		Log.info("Prepare for pre-condition: an actived account is existing");
		homePage.open();
		homePage.gotoPage(MenuItem.REGISTER);
		registerPage.createAccount(account);
		fakeEmailPage = homePage.gotoFakeEmailPage(Constant.FAKE_EMAIL_WEB_URL);
		fakeEmailPage.clickConfirmEmail(email);
		BrowserUtils.switchToLatestWindow();
		
		Log.info("TC10 - Reset password shows error if the new password is same as current");
		Log.info("Step1 - Navigate to QA Railway Website");
		homePage.open();
		
		Log.info("Step2 - Click on \"Forgot Password page\" link");
		loginPage = homePage.gotoPage(MenuItem.LOGIN);
		resetPasswordPage = loginPage.clickResetPassword();
		
		Log.info("Step3 - Enter the email address of the activated account");
		Log.info("Step4 - Click on \"Send Instructions\" button");
		resetPasswordPage.requestResetPassword(account.getEmail());
		
		Log.info("Step5 - Login to the mailbox (the same mailbox when creating account) ");
		fakeEmailPage = homePage.gotoFakeEmailPage(Constant.FAKE_EMAIL_WEB_URL);

		Log.info("Step6 - Open email with subject contaning \"Please reset your password\" and the email of the account at step 3");
		Log.info("Step7 - Click on reset link");
		expectedResetPasswordToken = fakeEmailPage.clickResetPasswordEmailAndReturnToken(account.getEmail());
		
		Log.info("Vefiry redirect to Railways page and Form \"Password Change Form\" is shown with the reset password token");
		BrowserUtils.switchToWindowByTitle("Safe Railway - Password Reset");
		actualResetPasswordToken = setPasswordPage.getResetToken();
		Assert.assertEquals(actualResetPasswordToken, expectedResetPasswordToken, "Reset password token is not displayed as expected");
		
		Log.info("Step8 - Input same password into 2 fields  \"new password\" and \"confirm password\"");
		Log.info("Step9 - Click Reset Password");
		setPasswordPage.setNewPassword(account.getPassword());
		
		Log.info("Verify that message " + expectedMsg + "  is shown.");
		actualMsg = loginPage.getLoginErrorMessage();
		Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Error message is not displayed as expected");
	}

}
