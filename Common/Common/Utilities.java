package Common;

import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.util.UUID;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import Constant.Constant;

public class Utilities {
	
	public static WebElement findElement(By element) {
        return Constant.WEBDRIVER.findElement(element);
    }

    public static String getElementText(By element) {
        return Constant.WEBDRIVER.findElement(element).getText();
    }

    public static String getAttributeValue(By element, String attribute) {
        return Constant.WEBDRIVER.findElement(element).getAttribute(attribute);
    }

    public static void enter(By locator, String text) {
    	WaitUtils.waitForVisible(locator);
    	WebElement element = Constant.WEBDRIVER.findElement(locator);
        element.sendKeys(text);
    }

    public static void selectByVisibleText(By locator, String text) {
        Select dropdown = new Select(Constant.WEBDRIVER.findElement(locator));
        dropdown.selectByVisibleText(text);
    }

    public static void clickElement(By locator) {
        WebElement element = Constant.WEBDRIVER.findElement(locator);
        element.click();
    }

    

    public static boolean isElementDisplayed(By locator) {
        try {
            WebElement element = Constant.WEBDRIVER.findElement(locator);
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

	public static String getProjectPath() {
		return System.getProperty("user.dir");
	}
	
	public static String generateRandomString() {
		return UUID.randomUUID().toString().substring(0, 8);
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
