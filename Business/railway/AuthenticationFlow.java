package railway;

public class AuthenticationFlow {

	public static GeneralPage login(Account account) {
		HomePage homePage = new HomePage();
		homePage.open();
		homePage.gotoPage(MenuItem.LOGIN);
		LoginPage loginPage = new LoginPage();
		return loginPage.login(account);
	}

}
