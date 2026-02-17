package commonn;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import railway.Constant;

public class WaitUtils {
	
	public static By waitForClickable(By locator) {
		return waitForClickable(locator, Constant.TIMEOUT);
	}

	public static By waitForClickable(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(Constant.WEBDRIVER, Duration.ofSeconds(timeout));
		wait.until(ExpectedConditions.elementToBeClickable(locator));
		return locator;
	}
	
	public static By waitForVisible(By locator) {
		return waitForVisible(locator,Constant.TIMEOUT);
	}
	
	public static By waitForVisible(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(Constant.WEBDRIVER, Duration.ofSeconds(timeout));
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		return locator;
	}
	
	public static void waitUntilStale(By locator) {
		try {
			WebDriverWait wait = new WebDriverWait(Constant.WEBDRIVER, Duration.ofSeconds(Constant.TIMEOUT));
			wait.until(ExpectedConditions.stalenessOf(Constant.WEBDRIVER.findElement(locator)));
		} catch (Exception e) {
		    throw new RuntimeException("Element did not become stale", e);
		}

	}
	
	public static void waitUntilElementRefreshed(By locator) {
	    WebDriverWait wait = new WebDriverWait(Constant.WEBDRIVER, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.refreshed(
	            ExpectedConditions.presenceOfElementLocated(locator)));
	}

	
	public static void waitForPresence(By locator) {
        new WebDriverWait(Constant.WEBDRIVER,Duration.ofSeconds(30)).until(
                ExpectedConditions.presenceOfElementLocated(locator)
        );
    }
	
	public static void waitForPageLoad(int seconds) {
		new WebDriverWait(Constant.WEBDRIVER, Duration.ofSeconds(10))
	    .until(driver -> 
	        "complete".equals(
	            (String) ((JavascriptExecutor) driver)
	                .executeScript("return document.readyState")
	        )
	    );
	}
	
	public static void waitForSeconds(int seconds) {
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
	
	public static Alert waitForAlert() {
	    return waitForAlert(Constant.TIMEOUT);
	}

	public static Alert waitForAlert(int timeout) {
	    WebDriverWait wait = new WebDriverWait(
	            Constant.WEBDRIVER,
	            Duration.ofSeconds(timeout)
	    );
	    return wait.until(ExpectedConditions.alertIsPresent());
	}

}
