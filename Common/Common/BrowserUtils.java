package common;

import java.util.Set;
import java.util.concurrent.StructuredTaskScope.TimeoutException;

import railway.Constant;

public class BrowserUtils {
	
	/**
     * Switch to newest opened window (phổ biến nhất)
     */
    public static void switchToLatestWindow() {
        String currentWindow = Constant.WEBDRIVER.getWindowHandle();

        for (String window : Constant.WEBDRIVER.getWindowHandles()) {
            if (!window.equals(currentWindow)) {
                Constant.WEBDRIVER.switchTo().window(window);
                return;
            }
        }
    }
    
    /**
     * Switch to window by title
     */
    public static void switchToWindowByTitle(String title) {
        Set<String> windows = Constant.WEBDRIVER.getWindowHandles();

        for (String window : windows) {
            Constant.WEBDRIVER.switchTo().window(window);
            if (Constant.WEBDRIVER.getTitle().contains(title)) {
                return;
            }
        }
        throw new RuntimeException("No window with title: " + title);
    }
    
    /**
     * Switch to window by URL
     */
    public static void switchToWindowByUrl(String url) {
        Set<String> windows = Constant.WEBDRIVER.getWindowHandles();

        for (String window : windows) {
            Constant.WEBDRIVER.switchTo().window(window);
            if (Constant.WEBDRIVER.getCurrentUrl().contains(url)) {
                return;
            }
        }
        throw new RuntimeException("No window with URL contains: " + url);
    }
    
    /**
     * Close current window
     */
    public static void closeCurrentWindow() {
        Constant.WEBDRIVER.close();
    }
    
 // ================= ALERT =================

    public static void acceptAlert() {
        WaitUtils.waitForAlert().accept();
    }

    public static void dismissAlert() {
        WaitUtils.waitForAlert().dismiss();
    }

    public static String getAlertText() {
        return WaitUtils.waitForAlert().getText();
    }

    public static boolean isAlertPresent() {
        try {
            WaitUtils.waitForAlert(2);
            return true;
        } catch (@SuppressWarnings("preview") TimeoutException e) {
            return false;
        }
    }

}
