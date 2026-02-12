package railway;

import java.time.format.DateTimeFormatter;

import org.openqa.selenium.WebDriver;

public class Constant {
	public static WebDriver WEBDRIVER;
	public static final String RAILWAY_URL = "http://saferailway.somee.com/Page/HomePage.cshtml";
	public static final String USERNAME = "bchothngc@gmail.com";
	public static final String PASSWORD = "12345678";
	public static final String INVALID_PASSWORD = "!S2";
	public static final String FAKE_EMAIL_WEB_URL = "https://www.guerrillamail.com/";
	public static final int TIMEOUT = 25;
	public static final String DATE_FORMAT = "M/d/yyyy";
	public static final DateTimeFormatter DEFAULT_DATE_FORMATER = DateTimeFormatter.ofPattern(DATE_FORMAT);
	
	//System message
	public static final String MSG_WELCOME_USER = "Welcome %s";
	public static final String MSG_PROBLEM_WITH_LOGIN = "There was a problem with your login and/or errors exist in your form.";
    public static final String MSG_INVALID_USERNAME_PASSWORD = "Invalid username or password. Please try again.";
    public static final String MSG_RUN_OUT_OF_TRY_LOGIN = "You have used 4 out of 5 login attempts. After all 5 have been used, you will be unable to login for 15 minutes.";
    
    public static final String MSG_REGISTER_SUCCESSFULLY = "You're here";
    public static final String MSG_REGISTER_FAILED = "There're errors in the form. Please correct the errors and try again.";
    public static final String MSG_REGISTER_FAILED_EMAIL_USED = "This email address is already in use.";
    public static final String MSG_PASSWORD_FIELD = "Invalid password length";
    public static final String MSG_PID_FIELD = "Invalid ID length";
    public static final String MSG_REGISTER_THANK_YOU = "Thank you for registering your account";
    public static final String MSG_REGISTER_SUCCESS = "Registration Confirmed! You can now log in to the site.";
    public static final String MSG_RESET_PASSWORD_SUCCESS = "Password changed! Click here to login.";
    public static final String MSG_RESET_PASSWORD_SAME_PASSWORD_ERROR = "The new password cannot be the same with the current password";
    public static final String MSG_RESET_PASSWORD_FAILED_MESSAGE = "Could not reset password. Please correct the errors and try again.";
    public static final String MSG_RESET_PASSWORD_CONFIRM_PASSWORD_NOT_MATCH_ERROR = "The password confirmation did not match the new password.";
    public static final String MSG_CONFIRM_RESET_PASSWORD_ERROR = "The password confirmation did not match the new password.";
    
    
    public static final String BOOK_TICKET_SUCCESS = "Ticket booked successfully!";
    public static final String TICKET_TITLE_TABLE_FORMAT = "Ticket price from %s to %s";
    
    //Page title
    public static final String HOME_TITLE = "Welcome to Safe Railway";
    
    
}
