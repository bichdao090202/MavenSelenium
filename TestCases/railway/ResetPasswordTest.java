package railway;

import org.testng.Assert;
import org.testng.annotations.Test;

import common.BrowserUtils;
import common.HelperUtil;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

@Feature("ResetPassword")
public class ResetPasswordTest extends TestBase {

    /**
     * Reset password shows error if the new password is same as current
     */
	@Test(description = "TC10 - Reset password shows error if the new password is same as current.")
	@Description("Verify that resetting password fails when the new password is the same as the current password and an appropriate error message is displayed.")
	@Severity(SeverityLevel.CRITICAL)
    public void TC10_ResetPasswordWithCurrentPassword() {
        Account account = new Account(HelperUtil.randomEmail("@sharklasers.com"), HelperUtil.randomString(), HelperUtil.randomNumber(8));
        String expectedMsg = Constant.MSG_RESET_PASSWORD_SAME_PASSWORD_ERROR;

        log.info("Pre-condition: an actived account is existing.");
        AccountManagementFlow.createAccount(account);
        AccountManagementFlow.activateAccountWithGuerrilla(account);

        log.info("TC10 - Reset password shows error if the new password is same as current.");
        log.info("Step1 - Navigate to QA Railway Website");
        homePage.open();

        log.info("Step2 - Click on \"Forgot Password page\" link");
        loginPage = homePage.gotoPage(MenuItem.LOGIN);
        resetPasswordPage = loginPage.clickResetPassword();

        log.info("Step3 - Enter the email address of the activated account");
        log.info("Step4 - Click on \"Send Instructions\" button");
        resetPasswordPage.requestResetPassword(account.getEmail());

        log.info("Step5 - Login to the mailbox (the same mailbox when creating account) ");
        log.info("Step6 - Open email with subject contaning \"Please reset your password\" and the email of the account at step 3");
        log.info("Step7 - Click on reset link");
        fakeEmailPage = homePage.gotoGuerrillaEmailPage();
        String expectedResetPasswordToken = fakeEmailPage.clickResetPasswordEmail(account.getEmail());

        log.info("Verify redirect to Railways page and Form \"Password Change Form\" is shown with the reset password token.");
        BrowserUtils.switchToWindowByTitle("Safe Railway - Password Reset");
        Assert.assertTrue(generalPage.isRailwayPage(), "User is not redirected to Railway page.");
        Assert.assertTrue(setPasswordPage.isFormResetPasswordDisplay(), "The Form \"Password Change Form\" is not shown");
        String actualResetPasswordToken = setPasswordPage.getResetToken();
        Assert.assertEquals(actualResetPasswordToken, expectedResetPasswordToken, "Reset password token displayed on Password Reset page is incorrect.");

        log.info("Step8 - Input same password into 2 fields  \"new password\" and \"confirm password\"");
        log.info("Step9 - Click Reset Password");
        setPasswordPage.setNewPassword(account.getPassword(), account.getPassword());

        log.info("Verify message \"" + expectedMsg + "\" is shown.");
        String actualMsg = setPasswordPage.getMessageError();
        Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Error message for using the current password as new password is incorrect.");
    }

    /**
     * Reset password shows error if the new password and confirm password doesn't match
     */
	@Test(description = "TC11 - Reset password shows error if new password and confirm password do not match.")
	@Description("Verify that resetting password fails when new password and confirm password are different, showing both form-level and field-level error messages.")
	@Severity(SeverityLevel.NORMAL)
    public void TC11_ResetPasswordWithNonMatchingConfirmPassword() {
        Account account = new Account(HelperUtil.randomEmail("@sharklasers.com"), HelperUtil.randomString(), HelperUtil.randomNumber(8));
        String newPassword = HelperUtil.randomNumber(8);
        String confirmNewPassword = HelperUtil.randomNumber(8);
        String expectedFormErrorMessage = Constant.MSG_RESET_PASSWORD_FAILED_MESSAGE;
        String expectedConfirmPasswordError = Constant.MSG_RESET_PASSWORD_CONFIRM_PASSWORD_NOT_MATCH_ERROR;

        log.info("Pre-condition: an actived account is existing.");
        AccountManagementFlow.createAccount(account);
        AccountManagementFlow.activateAccountWithGuerrilla(account);

        log.info("TC11 - Reset password shows error if the new password and confirm password doesn't match.");
        log.info("Step1 - Navigate to QA Railway Website");
        homePage.open();

        log.info("Step2 - Click on \"Forgot Password page\" link");
        loginPage = homePage.gotoPage(MenuItem.LOGIN);
        resetPasswordPage = loginPage.clickResetPassword();

        log.info("Step3 - Enter the email address of the activated account");
        log.info("Step4 - Click on \"Send Instructions\" button");
        resetPasswordPage.requestResetPassword(account.getEmail());

        log.info("Step5 - Login to the mailbox (the same mailbox when creating account) ");
        fakeEmailPage = homePage.gotoGuerrillaEmailPage();

        log.info("Step6 - Open email with subject contaning \"Please reset your password\" and the email of the account at step 3");
        log.info("Step7 - Click on reset link");
        String expectedResetPasswordToken = fakeEmailPage.clickResetPasswordEmail(account.getEmail());

        log.info("Verify redirect to Railways page and Form \"Password Change Form\" is shown with the reset password token.");
        BrowserUtils.switchToWindowByTitle("Safe Railway - Password Reset");
        Assert.assertTrue(generalPage.isRailwayPage(), "User is not redirected to Railway page.");
        Assert.assertTrue(setPasswordPage.isFormResetPasswordDisplay(), "The Form \"Password Change Form\" is not shown");
        String actualResetPasswordToken = setPasswordPage.getResetToken();
        Assert.assertEquals(actualResetPasswordToken, expectedResetPasswordToken, "Reset password token displayed on Password Reset page is incorrect.");

        log.info("Step8 - Input different input into 2 fields  \"new password\" and \"confirm password\"");
        log.info("Step9 - Click Reset Password");
        setPasswordPage.setNewPassword(newPassword, confirmNewPassword);

        log.info("Error message \"" + expectedFormErrorMessage + "\" displays above the form.");
        String actualMsgForm = setPasswordPage.getMessageError();
        Assert.assertEquals(actualMsgForm.trim(), expectedFormErrorMessage.trim(), "Form-level error message is incorrect when new password and confirm password do not match.");

        log.info("Error message \"" + expectedConfirmPasswordError + "\" displays next to the confirm password field.");
        String actualConfirmPasswordError = setPasswordPage.getConfirmErrorMessage();
        Assert.assertEquals(actualConfirmPasswordError.trim(), expectedConfirmPasswordError.trim(), "Confirm Password field error message is incorrect when passwords do not match.");
    }
}
