package Common;

import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.util.Random;
import java.util.UUID;

public class HelperUtil {
	
	/**
	 * @return random string with default length is 8 characters.
	 */
	public static String randomString() {
		return UUID.randomUUID().toString().substring(0, 8);
	}
	
	
	public static String randomString(int length) {
		return UUID.randomUUID().toString().substring(0, length);
	}
	
	/**
	 * @return random email with default domain is "@gmail.com".
	 */
	public static String randomEmail() {
		return randomString()+"@gmail.com";
	}
	
	
	/**
	 * @param emailDomain domain for email.
	 * @return email with doman is provided.
	 * Throw exeption when doman format is invalid. 
	 */
	public static String randomEmail(String emailDomain) {
	    boolean isEmailDomain =
	            emailDomain.matches("^@[A-Za-z0-9-]+(\\.[A-Za-z]{2,})+$");

	    if (!isEmailDomain) {
	        throw new IllegalArgumentException(
	            "Invalid email domain: " + emailDomain
	        );
	    }

	    return randomString() + emailDomain;
	}
	
	
	/**
	 * @param length of random number.
	 * @return random number with string format.
	 */
	public static String randomNumber(int length) {
	    StringBuilder sb = new StringBuilder();
	    Random random = new Random();

	    for (int i = 0; i < length; i++) {
	        sb.append(random.nextInt(10));
	    }
	    return sb.toString();
	}
	
	public static String getTextFromClipboard() {
        try {
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            return (String) clipboard.getData(DataFlavor.stringFlavor);
        } catch (Exception e) {
            return null;
        }
    }
	
	public static String getProjectPath() {
		return System.getProperty("user.dir");
	}

	
}
