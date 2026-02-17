package railway;

import railwayy.GeneralPage;
import railwayy.HomePage;
import railwayy.LoginPage;

public class AuthenticationFlow {

	public static GeneralPage login(Account account) {
		HomePage homePage = new HomePage();
		homePage.open();
		homePage.gotoPage(MenuItem.LOGIN);
		LoginPage loginPage = new LoginPage();
		return loginPage.login(account);
	}

}
