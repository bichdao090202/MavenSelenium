package railway;

import common.HelperUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends TestBase {

    /**
     * User can log into Railway with valid username and password
     */
    @Test
    public void TC01_LoginWithValidUsernameAndPassword() {
        Account account = new Account(Constant.USERNAME, Constant.PASSWORD);
        String expectedMsg = String.format(Constant.MSG_WELCOME_USER, Constant.USERNAME);

        log.info("TC01 - User can log into Railway with valid username and password.");
        log.info("Step1 - Navigate to QA Railway Website");
        homePage.open();

        log.info("Step2 - Click on \"Login\" tab");
        homePage.gotoPage(MenuItem.LOGIN);

        log.info("Step3 - Enter valid Email and Password");
        log.info("Step4 - Click on \"Login\" button");
        generalPage = loginPage.login(account);

        log.info("Verify user is logged into Railway.");
        boolean isRedirectedToHomePage = (generalPage instanceof HomePage);
        Assert.assertTrue(isRedirectedToHomePage, "User should be redirected to HomePage after successful login.");

        log.info("Verify welcome user message is displayed.");
        String actualMsg = generalPage.getWelcomeMessage();
        Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Welcome message is not displayed as expected.");
    }

    /**
     * User cannot log in with blank "Username" textbox
     */
    @Test
    public void TC02_LoginWithBlankUsername() {
        Account account = new Account("", Constant.PASSWORD);
        String expectedMsg = Constant.MSG_PROBLEM_WITH_LOGIN;

        log.info("TC02 - User cannot login with blank \"Username\" textbox.");
        log.info("Step1 - Navigate to QA Railway Website");
        homePage.open();

        log.info("Step2 - Click on \"Login\" tab");
        homePage.gotoPage(MenuItem.LOGIN);

        log.info(
                "Step3 - User doesn't type any words into \"Username\" textbox but enter valid information into \"Password\" textbox ");
        log.info("Step4 - Click on \"Login\" button");
        loginPage.login(account);

        log.info("Verify user can't login and message \"" + expectedMsg + "\" appears.");
        String actualMsg = loginPage.getLoginErrorMessage();
        Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Login error message is incorrect.");
    }

    /**
     * User cannot log into Railway with invalid password
     */
    @Test
    public void TC03_LoginWithInvalidPassword() {
        Account account = new Account(Constant.USERNAME, "@@");
        String expectedMsg = Constant.MSG_PROBLEM_WITH_LOGIN;

        log.info("TC03 - User cannot log into Railway with invalid password.");
        log.info("Step1 - Navigate to QA Railway Website");
        homePage.open();

        log.info("Step2 - Click on \"Login\" tab");
        homePage.gotoPage(MenuItem.LOGIN);

        log.info("Step3 - Enter valid Email and invalid Password");
        log.info("Step4 - Click on \"Login\" button");
        loginPage.login(account);

        log.info("Verify error message \"" + expectedMsg + "\" is displayed.");
        String actualMsg = loginPage.getLoginErrorMessage();
        Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Login error message should be displayed when entering invalid password.");
    }

    /**
     * System shows message when user enters wrong password many times
     */
    @Test
    public void TC04_LoginWithWrongPasswordManyTimes() {
        Account account = new Account(Constant.USERNAME, HelperUtil.randomString());
        String expectedMsg = Constant.MSG_INVALID_USERNAME_PASSWORD;

        log.info("TC04 - System shows message when user enters wrong password many times.");
        log.info("Step1 - Navigate to QA Railway Website");
        homePage.open();

        log.info("Step2 - Click on \"Login\" tab");
        homePage.gotoPage(MenuItem.LOGIN);

        log.info("Step3 - Enter valid Email and invalid Password");
        log.info("Step4 - Click on \"Login\" button");
        loginPage.login(account);

        log.info("Verify \"" + expectedMsg + "\" is shown.");
        String actualMsg = loginPage.getLoginErrorMessage();
        Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Login error message should be displayed after entering invalid password.");

        log.info("Step5 - Repeat step 3 and 4 three more times");
        for (int i = 0; i < 3; i++) {
            loginPage.login(account);
        }

        log.info("Verify user can't login and message \"" + Constant.MSG_RUN_OUT_OF_TRY_LOGIN + "\" appears.");
        actualMsg = loginPage.getLoginErrorMessage();
        expectedMsg = Constant.MSG_RUN_OUT_OF_TRY_LOGIN;
        Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Account should be locked after entering wrong password multiple times.");
    }

    /**
     * User can't log in with an account hasn't been activated
     */
    @Test
    public void TC05_LoginWithUnactiveAccount() {
        String expectedMsg = Constant.MSG_INVALID_USERNAME_PASSWORD;
        Account inactiveAccount = new Account(HelperUtil.randomEmail(), HelperUtil.randomString(), HelperUtil.randomNumber(8));

        log.info("TC05 - User can't login with an account hasn't been activated.");
        log.info("Pre-condition: a not-active account is existing.");
        AccountManagementFlow.createAccount(inactiveAccount);

        log.info("Step1 - Navigate to QA Railway Website");
        homePage.open();

        log.info("Step2 - Click on \"Login\" tab");
        homePage.gotoPage(MenuItem.LOGIN);

        log.info("Step3 - Enter username and password of account hasn't been activated.");
        log.info("Step4 - Click on \"Login\" button");
        loginPage.login(inactiveAccount);

        log.info("Verify user can't login and message \"" + expectedMsg + "\" appears.");
        String actualMsg = loginPage.getLoginErrorMessage();
        Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Login should fail for an inactive account.");
    }
}
