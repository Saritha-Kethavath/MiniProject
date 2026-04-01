package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class BasePage {
    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    protected void click(By locator) {
        WaitUtils.waitForClickable(driver, locator).click();
        WaitUtils.slowDown(2);
    }

    protected void type(By locator, String text) {
        WaitUtils.waitForVisibility(driver, locator).sendKeys(text);
        WaitUtils.slowDown(2);
    }
}
