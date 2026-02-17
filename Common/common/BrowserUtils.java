package common;

import railway.Constant;

import java.util.Set;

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

    public static void acceptAlert() {
        WaitUtils.waitForAlert().accept();
    }

}
