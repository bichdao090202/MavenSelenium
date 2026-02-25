package common;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import io.qameta.allure.Attachment;
import railway.Constant;

public class AllureListener implements ITestListener {
	@Override
	public void onTestFailure(ITestResult result) {
	    WebDriver driver = Constant.WEBDRIVER;
	    if (driver != null) {
	        attachScreenshot(driver);
	    }
	}
	
	@Attachment(value = "Screenshot on failure", type = "image/png")
    public static byte[] attachScreenshot(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }
}