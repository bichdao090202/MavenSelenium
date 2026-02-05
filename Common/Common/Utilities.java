package Common;

import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;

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
	
	public static String getTextFromClipboard() {
        try {
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            return (String) clipboard.getData(DataFlavor.stringFlavor);
        } catch (Exception e) {
            return null;
        }
    }
	
	
}
