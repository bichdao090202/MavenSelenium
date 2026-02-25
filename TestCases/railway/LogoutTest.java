package railway;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

@Feature("Logout")
public class LogoutTest extends TestBase {

    /**
     * User is redirected to Home page after logging out
     */
	@Test(description = "TC06 - User is redirected to Home page after logging out.")
	@Description("Verify that a logged-in user can log out successfully, is redirected to Home page, and the Log out tab disappears.")
	@Severity(SeverityLevel.NORMAL)
    public void TC06_Logout() {
        Account account = new Account(Constant.USERNAME, Constant.PASSWORD);

        log.info("TC06 - User is redirected to Home page after logging out.");
        log.info("Step1 - Navigate to QA Railway Website");
        homePage.open();
        
        log.info("Step2 - Login with valid Email and Password");
        loginPage = homePage.gotoPage(MenuItem.LOGIN);
        homePage = loginPage.login(account);

        log.info("Step3 - Click on \"FAQ\" tab");
        faqPage = homePage.gotoPage(MenuItem.FAQ);

        log.info("Step4 - Click on \"Log out\" tab");
        homePage.gotoPage(MenuItem.LOGOUT);

        log.info("Verify Home page displays.");
        Assert.assertTrue(homePage.isHomePage(), "Home page should be displayed after logging out.");

        log.info("Verify \"Log out\" tab is disappeared.");
        Assert.assertFalse(homePage.isLogoutDisplayed(), "Log out tab should not be displayed after logging out.");
    }

}
