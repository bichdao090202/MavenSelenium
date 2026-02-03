package Common;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import Constant.Constant;

public class Utilities {

	public static String getProjectPath() {
		return System.getProperty("user.dir");
	}
	
	public static String generateRandomString() {
		return "fghjkl";
	}
	
	public static String generateRandomEmail() {
		return "sfdjdhfkdf@fgsdfkd.com";
	}
	
	public static void scrollToElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) Constant.WEBDRIVER;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }
	
	
}
