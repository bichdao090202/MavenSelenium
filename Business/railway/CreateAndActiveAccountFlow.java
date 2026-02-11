package railway;

import common.BrowserUtils;
import guerrillaemail.GuerrillaEmailPage;

public class CreateAndActiveAccountFlow {
	
	/**
	 * Create a new account and activate it via Guerrilla email.
	 * 
	 * Preconditions: Account email must be a valid Guerrilla email address.
	 *    
	 * @param account account information used for registration
	 * @return the activated account. 
	 */
	public static Account createAndActivateAccount (Account account) {
		HomePage homePage = new HomePage();
		homePage.open();
		RegisterPage registerPage = homePage.gotoPage(MenuItem.REGISTER);
		registerPage.createAccount(account);
		GuerrillaEmailPage guerrillaEmailPage = homePage.gotoGuerrillaEmailPage(Constant.FAKE_EMAIL_WEB_URL);
		guerrillaEmailPage.clickConfirmEmail(account.getEmail());
		BrowserUtils.switchToLatestWindow();
		return account;
	}

}
