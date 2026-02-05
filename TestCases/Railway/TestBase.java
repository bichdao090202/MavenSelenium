package Railway;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import Constant.Constant;

public class TestBase {
	
	@BeforeMethod
	public void beforeMethod() {
		//System.setProperty("webdriver.chrome.driver", Utilities.getProjectPath()+"\\Executable\\chromedriver.exe");
		Constant.WEBDRIVER = new ChromeDriver();
		Constant.WEBDRIVER.manage().window().maximize();
//		Constant.WEBDRIVER.manage().window().setSize(new Dimension(1020, 1080));
	}
	
	@AfterMethod
	public void afterMethod() {
//		Constant.WEBDRIVER.quit();
	}

}
