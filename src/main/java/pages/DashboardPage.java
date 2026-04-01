package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public boolean verifyURL() {
        return driver.getCurrentUrl().contains("dashboard");
    }
}
