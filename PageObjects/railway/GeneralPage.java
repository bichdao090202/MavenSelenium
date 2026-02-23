package railway;

import common.ElementUtils;
import guerrillaemail.GuerrillaEmailPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public abstract class GeneralPage {
    private String menuTab = "//div[@id='menu']//li/a[span[text()='%s']]";
    private final By tabLogout = By.xpath("//div[@id='menu']//a[@href='/Account/Logout']");
    private final By lblWelcomeMessage = By.xpath("//div[@class='account']/strong");
    private final By lblCurrentTab = By.xpath("//li[@class='selected']");

    public String getWelcomeMessage() {
        return ElementUtils.getElementText(lblWelcomeMessage);
    }

    protected WebElement getMenuItem(MenuItem item) {
        By byTab = By.xpath(String.format(menuTab, item.getValueTab()));
        return Constant.WEBDRIVER.findElement(byTab);
    }

    @SuppressWarnings("unchecked")
    public <T extends GeneralPage> T gotoPage(MenuItem item) {
        this.getMenuItem(item).click();
        switch (item) {
            case LOGIN:
                return (T) new LoginPage();
            case TICKET_PRICE:
                return (T) new TicketPricePage();
            case BOOK_TICKET:
                return (T) new BookTicketPage();
            case REGISTER:
                return (T) new RegisterPage();
            case FAQ:
                return (T) new FAQPage();
            case HOME:
                return (T) new HomePage();
            case TIMETABLE:
                return (T) new TimeTablePage();
            case MY_TICKET:
                return (T) new MyTicketPage();
            case LOGOUT:
                return (T) new HomePage();
            default:
                return (T) new HomePage();
        }
    }

    public GuerrillaEmailPage gotoGuerrillaEmailPage() {
        Constant.WEBDRIVER.navigate().to(Constant.FAKE_EMAIL_WEB_URL);
        return new GuerrillaEmailPage();
    }

    public boolean isLogoutDisplayed() {
        try {
            return Constant.WEBDRIVER.findElement(tabLogout).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getCurrentTabName() {
        return ElementUtils.getElementText(lblCurrentTab);
    }
    
    public boolean isRailwayPage() {
    	System.out.println(Constant.WEBDRIVER.getCurrentUrl());
    	return Constant.WEBDRIVER.getCurrentUrl().contains("saferailway.somee.com");
    }

}
