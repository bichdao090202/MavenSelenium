package railway;

import railway.GeneralPage;
import railway.HomePage;
import railway.LoginPage;

public class AuthenticationFlow {

	public static GeneralPage login(Account account) {
		HomePage homePage = new HomePage();
		homePage.open();
		homePage.gotoPage(MenuItem.LOGIN);
		LoginPage loginPage = new LoginPage();
		return loginPage.login(account);
	}

}
