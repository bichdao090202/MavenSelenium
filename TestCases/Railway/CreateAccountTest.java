package Railway;

import org.testng.Assert;
import org.testng.annotations.Test;

import Common.Utilities;
import Constant.Constant;
import Enums.MenuItem;
import entity.Account;

public class CreateAccountTest extends TestBase {
	
	/**
	 * User can't create account with an already in-use email
	 */
	@Test
	public void TC07() {
		Account account;
		String pid = "12345678";
		String actualMsg;
		String expectedMsg;
		
		homePage.open();
		homePage.gotoPage(MenuItem.REGISTER);
		account = new Account(Constant.USERNAME,Constant.PASSWORD,pid);
		registerPage.createAccount(account);
		
		actualMsg = registerPage.getFormRegisterErrorMessage();
		expectedMsg = "This email address is already in use.";
		Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Error message is not displayed as expected");
	}
	
	/**
	 * User can't create account while password and PID fields are empty
	 */
	@Test
	public void TC08() {
		Account account;
		String actualFormErrorMsg;
		String expectedFormErrorMsg;
		String actualPassworErrorMsg;
		String expectedPassworErrorMsg;
		String actualPidErrorMsg;
		String expectedPidErrorMsg;
		
		homePage.open();
		homePage.gotoPage(MenuItem.REGISTER);
		account = new Account(Constant.USERNAME,"","");
		registerPage.createAccount(account);
		
		actualFormErrorMsg = registerPage.getFormRegisterErrorMessage();
		expectedFormErrorMsg = "There're errors in the form. Please correct the errors and try again.";
		actualPassworErrorMsg = registerPage.getPasswordRegisterErrorMessage();
		expectedPassworErrorMsg = "Invalid password length";
		actualPidErrorMsg = registerPage.getPidRegisterErrorMessage();
		expectedPidErrorMsg = "Invalid ID length";
		
		Assert.assertEquals(actualFormErrorMsg.trim(), expectedFormErrorMsg.trim(), "Form error message is not displayed as expected");
		Assert.assertEquals(actualPassworErrorMsg.trim(), expectedPassworErrorMsg.trim(), "Password error message is not displayed as expected");
		Assert.assertEquals(actualPidErrorMsg.trim(), expectedPidErrorMsg.trim(), "Pid error message is not displayed as expected");
	}
	
	/**
	 * User create and activate account
	 */
	@Test
	public void TC09() {
		Account account;
		String password = "12345678";
		String pid = "12345678";
		String actualMsg;
		String expectedMsg;
		FakeEmailPage fakeEmailPage;
		String fakeEmail;
		
		fakeEmailPage = homePage.gotoFakeEmailPage(Constant.FAKEEMAILWEBPATH);
		fakeEmail = fakeEmailPage.getFakeEmail();
		System.out.println(fakeEmail);
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		
		homePage.open();
		homePage.gotoPage(MenuItem.REGISTER);
		account = new Account(fakeEmail,password,pid);
		registerPage.createAccount(account);
		
		actualMsg = registerPage.getThankYouMessage();
		expectedMsg = "Thank you for registering your account";
		Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Thank you message is not displayed as expected");
		

		fakeEmailPage = homePage.gotoFakeEmailPage(Constant.FAKEEMAILWEBPATH);
		
		
//		actualMsg = registerPage.getSuccessMessage();
//		expectedMsg = "Registration Confirmed! You can now log in to the site.";
//		Assert.assertEquals(actualMsg.trim(), expectedMsg.trim(), "Success message is not displayed as expected");
	}
	
	@Test
	public void TC10() {
		//tbmnthjn@sharklasers.com
		Account account;
		String password = "12345678";
		String pid = "12345678";
		String actualMsg;
		String expectedMsg;
		FakeEmailPage fakeEmailPage;
		String fakeEmail = "tbmnthjn";
		
		fakeEmailPage = homePage.gotoFakeEmailPage(Constant.FAKEEMAILWEBPATH);
		fakeEmailPage.clickConfirmEmail(fakeEmail);
		
		
	}
	
	
	

}
