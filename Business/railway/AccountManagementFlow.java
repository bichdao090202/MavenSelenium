package railway;

import commonn.BrowserUtils;
import guerrillaemail.GuerrillaEmailPage;
import railwayy.HomePage;
import railwayy.RegisterPage;

public class AccountManagementFlow {
	
	/**
	 * Create a new account in Railway Website.
	 * @param account account information used for registration
	 * @return the registed account. 
	 */
	public static Account createAccount (Account account) {
		HomePage homePage = new HomePage();
		homePage.open();
		RegisterPage registerPage = homePage.gotoPage(MenuItem.REGISTER);
		registerPage.createAccount(account);
		return account;
	}
	
	/**
	 * Activate a registed account via Guerrilla email.
	 * Preconditions: Account email must be a valid Guerrilla email address.
	 * @param account registed account
	 * @return the activated account. 
	 */
	public static Account activateAccountWithGuerrilla (Account account) {
		HomePage homePage = new HomePage();
		GuerrillaEmailPage guerrillaEmailPage = homePage.gotoGuerrillaEmailPage();
		guerrillaEmailPage.clickConfirmEmail(account.getEmail());
		BrowserUtils.switchToLatestWindow();
		return account;
	}
	

}
