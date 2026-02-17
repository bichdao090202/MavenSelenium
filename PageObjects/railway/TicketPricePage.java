package railway;

import common.ElementUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class TicketPricePage extends GeneralPage {
    private final By lblPageTitle = By.xpath("//h1");
    private final By lblTableTitle = By.xpath("//tr[@class='TableSmallHeader']");
    private final By lblSeatType = By.xpath("//th[normalize-space()='Seat type']/following-sibling::td");
    private final By lblPrice = By.xpath("//th[normalize-space()='Price (VND)']/following-sibling::td");

    public String getPageTitle() {
        return ElementUtils.getElementText(lblPageTitle);
    }

    public String getTableTitle() {
        return ElementUtils.getElementText(lblTableTitle);
    }

    public List<TicketPrice> getSeatPrices() {
        List<WebElement> seatElements = Constant.WEBDRIVER.findElements(lblSeatType);
        List<WebElement> priceElements = Constant.WEBDRIVER.findElements(lblPrice);
        List<TicketPrice> seatPrices = new ArrayList<>();
        for (int i = 0; i < seatElements.size(); i++) {
            String seatCode = seatElements.get(i).getText().trim();
            String priceText = priceElements.get(i).getText().trim();
            SeatType seatType = SeatType.fromCode(seatCode);
            int price = Integer.parseInt(priceText);
            seatPrices.add(new TicketPrice(seatType, price));
        }
        return seatPrices;
    }

}
