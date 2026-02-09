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
	 * Reset password shows error if the new password is same as current
	 */
	@Test
	public void TC10_RessetPasswordWithCurrentPassword() {
		String password = HelperUtil.randomString();
		String pid = HelperUtil.randomNumber(8);
		String email = HelperUtil.randomEmail("@sharklasers.com");
		Account account = new Account(email, password, pid);
//		Account account = new Account("830315f1@sharklasers.com","2ef821df","49295105");
		System.out.println(account);
		String actualMsg;
		String expectedMsg = Constant.MSG_RESET_PASSWORD_SAME_PASSWORD_ERROR;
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
		setPasswordPage.setNewPassword(account.getPassword(), account.getPassword());
		
		Log.info("Verify that message " + expectedMsg + " is shown.");
		actualMsg = setPasswordPage.getMessageError();
		Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Error message is not displayed as expected");
	}
	
	/**
	 * Reset password shows error if the new password and confirm password doesn't match
	 */
	@Test
	public void TC11() {
		String password = HelperUtil.randomString();
		String pid = HelperUtil.randomNumber(8);
		String email = HelperUtil.randomEmail("@sharklasers.com");
		Account account = new Account(email, password, pid);
//		Account account = new Account("830315f1@sharklasers.com","2ef821df","49295105");
		System.out.println(account);
		String newPassword = HelperUtil.randomNumber(8);
		String confirmNewPassword = HelperUtil.randomNumber(8);
		String actualMsgForm;
		String expectedMsgForm = Constant.MSG_RESET_PASSWORD_FAILED_MESSAGE;
		String actualConfirmPasswordError;
		String expectedConfirmPasswordError = Constant.MSG_RESET_PASSWORD_CONFIRM_PASSWORD_NOT_MATCH_ERROR;
		String expectedResetPasswordToken;
		String actualResetPasswordToken;
		
		Log.info("Prepare for pre-condition: an actived account is existing");
		homePage.open();
		homePage.gotoPage(MenuItem.REGISTER);
		registerPage.createAccount(account);
		fakeEmailPage = homePage.gotoFakeEmailPage(Constant.FAKE_EMAIL_WEB_URL);
		fakeEmailPage.clickConfirmEmail(email);
		BrowserUtils.switchToLatestWindow();
		
		Log.info("TC11 - Reset password shows error if the new password and confirm password doesn't match");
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
		
		Log.info("Step8 - Input different input into 2 fields  \"new password\" and \"confirm password\"");
		Log.info("Step9 - Click Reset Password");
		setPasswordPage.setNewPassword(newPassword,confirmNewPassword);
		
		Log.info("Error message " + expectedMsgForm + " displays above the form.");
		actualMsgForm = setPasswordPage.getMessageError();
		Assert.assertEquals(actualMsgForm.trim(), expectedMsgForm.trim(), "Error message is not displayed as expected");
		
		Log.info("Error message " + expectedConfirmPasswordError + " displays next to the confirm password field.");
		actualConfirmPasswordError = setPasswordPage.getMessageError();
		Assert.assertEquals(actualMsgForm.trim(), expectedConfirmPasswordError.trim(), "Confirm password error message is not displayed as expected");
	}

}
