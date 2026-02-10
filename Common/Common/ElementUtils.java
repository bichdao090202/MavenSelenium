package Common;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import Constant.Constant;

public class ElementUtils {

	public static WebElement findElement(By element) {
		return Constant.WEBDRIVER.findElement(element);
	}

	public static String getElementText(By locator) {
		WaitUtils.waitForVisible(locator);
		return Constant.WEBDRIVER.findElement(locator).getText();
	}

	public static String getElementProperty(By locator, String propertyName) {
		WaitUtils.waitForVisible(locator);
		return Constant.WEBDRIVER.findElement(locator).getAttribute(propertyName);
	}

	public static void enter(By locator, String text) {
		WaitUtils.waitForVisible(locator);
		Constant.WEBDRIVER.findElement(locator).sendKeys(text);
	}

	public static void clearAndEnter(By locator, String text) {
		WaitUtils.waitForVisible(locator);
		Constant.WEBDRIVER.findElement(locator).clear();
		Constant.WEBDRIVER.findElement(locator).sendKeys(text);
	}

	public static void clickElement(By locator) {
		WaitUtils.waitForClickable(locator);
		Constant.WEBDRIVER.findElement(locator).click();
	}

	public static boolean isElementDisplayed(By locator) {
		try {
			WebElement element = Constant.WEBDRIVER.findElement(locator);
			return element.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public static void scrollToElement(By locator) {
		JavascriptExecutor js = (JavascriptExecutor) Constant.WEBDRIVER;
		js.executeScript("arguments[0].scrollIntoView(true);", Constant.WEBDRIVER.findElement(locator));
	}
	
	public static void selectByVisibleText(By locator, String text) {
	    WaitUtils.waitForVisible(locator); WebElement element = Constant.WEBDRIVER.findElement(locator);
	    Select select = new Select(element);
	    select.selectByVisibleText(text);
	}
	
	/**
	 * Use for select element
	 * @param locator
	 * @param value
	 */
	public static void selectByValue(By locator, String value) {
	    WaitUtils.waitForVisible(locator);
	    Select select = new Select(Constant.WEBDRIVER.findElement(locator));
	    select.selectByValue(value);
	}
	
	/**
	 * Use for select element
	 * @param locator
	 * @param index
	 */
	public static void selectByIndex(By locator, int index) {
	    WaitUtils.waitForVisible(locator);
	    Select select = new Select(Constant.WEBDRIVER.findElement(locator));
	    select.selectByIndex(index);
	}
	
	/**
	 * Use for select element
	 * @param locator
	 * @return
	 */
	public static String getSelectedValue(By locator) {
	    WaitUtils.waitForVisible(locator);
	    Select select = new Select(Constant.WEBDRIVER.findElement(locator));
	    return select.getFirstSelectedOption().getAttribute("value");
	}
	
	/**
	 * Use for select element
	 * @param locator
	 * @return
	 */
	public static String getSelectedText(By locator) {
	    WaitUtils.waitForVisible(locator);
	    Select select = new Select(Constant.WEBDRIVER.findElement(locator));
	    return select.getFirstSelectedOption().getText().trim();
	}

	/**
	 * Use for table
	 * @param table
	 * @return
	 */
	public static Map<String, Integer> getHeaderIndexMap(WebElement table) {
		List<WebElement> headers = table.findElements(By.tagName("th"));
		
        Map<String, Integer> headerIndexMap = new HashMap<>();
        for (int i = 0; i < headers.size(); i++) {
        	headerIndexMap.put(headers.get(i).getText().toLowerCase().trim(), i);
        }
        return headerIndexMap;
    }

    /**
     * Use for table
     * @param row
     * @param headerMap
     * @param headerName
     * @return value string text
     */
    public static String getCellText(WebElement row, Map<String, Integer> headerMap, String headerName) {
        Integer index = headerMap.get(headerName);
        
        if (index==null) {
        	throw new RuntimeException("Header not found: " + headerName);
        }
        
        List<WebElement> cells = row.findElements(By.tagName("td"));
        return cells.get(index).getText().trim();
    }

    
	

	
	

}
