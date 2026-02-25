package railway;

import org.testng.Assert;
import org.testng.annotations.Test;

import common.BrowserUtils;
import common.HelperUtil;
import guerrillaemail.GuerrillaEmailPage;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

@Feature("CreateAccount")
public class CreateAccountTest extends TestBase {

    /**
     * User can't create account with an already in-use email
     */
	@Test(description = "TC07 - User can't create account with an already in-use email.")
	@Description("Verify that registration fails when using an email that is already registered and an appropriate error message is displayed.")
	@Severity(SeverityLevel.CRITICAL)
    public void TC07_createAccountWithInUseEmail() {
    	Account account = new Account(HelperUtil.randomEmail("@sharklasers.com"), HelperUtil.randomString(),
				HelperUtil.randomNumber(8));
    	String expectedMsg = Constant.MSG_REGISTER_FAILED_EMAIL_USED;

        log.info("Pre-condition: an actived account is existing.");
		AccountManagementFlow.createAccount(account);
		AccountManagementFlow.activateAccountWithGuerrilla(account);
        
        log.info("TC07 - User can't create account with an already in-use email.");
        log.info("Step1 - Navigate to QA Railway Website");
        homePage.open();

        log.info("Step2 -  Click on \"Register\" tab");
        homePage.gotoPage(MenuItem.REGISTER);

        log.info("Step3 - Enter information of the created account in Pre-condition");
        log.info("Step4 - Click on \"Register\" button");
        registerPage.createAccount(account);

        log.info("Verify error message \"" + expectedMsg + "\" displays above the form.");
        String actualMsg = registerPage.getFormRegisterErrorMessage();
        Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Form error message for used email is incorrect.");
    }

    /**
     * User can't create account while password and PID fields are empty
     */
	@Test(description = "TC08 - User can't create account while password and PID fields are empty.")
	@Description("Verify that registration fails when password and PID are empty, and corresponding field-level and form-level error messages are shown.")
	@Severity(SeverityLevel.NORMAL)
    public void TC08_CreateAccountWithEmptyPasswordAndPID() {
        Account account = new Account(HelperUtil.randomEmail(), "", "");
        String expectedFormErrorMsg = Constant.MSG_REGISTER_FAILED;
        String expectedPasswordErrorMsg = Constant.MSG_PASSWORD_FIELD;
        String expectedPidErrorMsg = Constant.MSG_PID_FIELD;

        log.info("TC08 - User can't create account while password and PID fields are empty.");
        log.info("Step1 - Navigate to QA Railway Website");
        homePage.open();

        log.info("Step2 - Click on \"Register\" tab");
        homePage.gotoPage(MenuItem.REGISTER);

        log.info("Step3 - Enter valid email address and leave other fields empty");
        log.info("Step4 - Click on \"Register\" button");
        registerPage.createAccount(account);

        log.info("Verify message \"" + expectedFormErrorMsg + "\" appears above the form.");
        String actualFormErrorMsg = registerPage.getFormRegisterErrorMessage();
        Assert.assertEquals(actualFormErrorMsg.trim(), expectedFormErrorMsg.trim(),
                "Form-level error message is incorrect when password and PID are empty.");

        log.info("Verify next to password fields, error message \"" + expectedPasswordErrorMsg + "\" displays.");
        String actualPasswordErrorMsg = registerPage.getPasswordRegisterErrorMessage();
        Assert.assertEquals(actualPasswordErrorMsg.trim(), expectedPasswordErrorMsg.trim(),
                "Password field error message is incorrect when password is empty.");

        log.info("Verify next to PID fields, error message \"" + expectedPidErrorMsg + "\" displays.");
        String actualPidErrorMsg = registerPage.getPidRegisterErrorMessage();
        Assert.assertEquals(actualPidErrorMsg.trim(), expectedPidErrorMsg.trim(),
                "PID field error message is incorrect when PID is empty.");
    }

    /**
     * User create and activate account
     */
	@Test(description = "TC09 - User can create and activate a new account successfully.")
	@Description("Verify that a user can register with valid information, activate the account via email confirmation, and see a success message.")
	@Severity(SeverityLevel.BLOCKER)
    public void TC09_CreateAndActivateAccount() {
        String expectedMsg = Constant.MSG_REGISTER_THANK_YOU;
        GuerrillaEmailPage guerrillaEmailPage = new GuerrillaEmailPage();
        Account account = new Account(HelperUtil.randomEmail("@sharklasers.com"), HelperUtil.randomString(), HelperUtil.randomNumber(8));

        log.info("TC09 - User create and activate account.");
        log.info("Step1 - Navigate to QA Railway Website");
        homePage.open();

        log.info("Verify Home page is shown with guide containing href \"create an account\" to \"Register\" page.");
        Assert.assertTrue(homePage.isHomePage(), "Home page is not displayed.");
        Assert.assertTrue(homePage.isRegisterLinkShow(), "\"Create an account\" link is not displayed on Home page.");

        log.info("Step2 - Click on \"Create an account\"");
        homePage.clickCreateAccountLink();

        log.info("Verify Register page is shown.");
        Assert.assertEquals(generalPage.getCurrentTabName(), MenuItem.REGISTER.getValueTab());

        log.info("Step3 - Enter valid information into all fields");
        log.info("Step4 - Click on \"Register\" button");
        registerPage.createAccount(account);

        log.info("Verify message \"" + expectedMsg + "\" is shown.");
        String actualMsg = registerPage.getThankYouMessage();
        Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Thank you message is not displayed as expected.");

        log.info("Step5 - Get email information (webmail address, mailbox and password) and navigate to that webmail");
        guerrillaEmailPage = homePage.gotoGuerrillaEmailPage();

        log.info("Step6 - Login to the mailbox");
        log.info(
                "Step7 - Open email with subject containing \"Please confirm your account\"  and the email of the new account at step 3");
        log.info("Step8 - Click on the activate link");
        guerrillaEmailPage.clickConfirmEmail(account.getEmail());

        log.info("Verify Redirect to Railways page and message \"" + Constant.MSG_REGISTER_SUCCESS + "\" is shown.");
        BrowserUtils.switchToLatestWindow();
        Assert.assertTrue(generalPage.isRailwayPage(), "User is not redirected to Railway page.");
        actualMsg = registerPage.getSuccessMessage();
        expectedMsg = Constant.MSG_REGISTER_SUCCESS;
        Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Success message is not displayed as expected.");
    }

}
