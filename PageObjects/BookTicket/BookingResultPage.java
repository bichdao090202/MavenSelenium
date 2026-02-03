package BookTicket;

import org.openqa.selenium.By;

import Constant.Constant;
import Railway.GeneralPage;

public class BookingResultPage extends GeneralPage {

    private By tableResult = By.xpath("//table[contains(@class,'WideTable')]");

    private By cellByHeader(String header) {
        return By.xpath("//th[text()='" + header + "']/ancestor::table//td");
    }

    public boolean isBookingResultDisplayed() {
        return Constant.WEBDRIVER.findElement(tableResult).isDisplayed();
    }

    public String getCellValue(int columnIndex) {
        return Constant.WEBDRIVER
                .findElement(By.xpath("//tr[@class='OddRow']/td[" + columnIndex + "]"))
                .getText();
    }
}
