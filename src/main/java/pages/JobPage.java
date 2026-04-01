package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JobPage extends BasePage {

    By adminTab = By.xpath("//span[normalize-space()='Admin']");
    By jobMenu = By.xpath("//span[normalize-space()='Job']");
    By jobTitles = By.xpath("//a[normalize-space()='Job Titles']");

    By addBtn = By.xpath("//button[contains(.,'Add')]");
    By jobTitleField = By.xpath("//div[@class='oxd-form-row']//input");
    By jobDescription = By.xpath("//textarea[@placeholder='Type description here']");
    By noteField = By.xpath("//textarea[@placeholder='Add note']");
    By saveBtn = By.xpath("//button[@type='submit']");

    public JobPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToJob() {
        click(adminTab);
        click(jobMenu);
        click(jobTitles);
    }

    public void addJob(String jobName, String descriptionText, String noteText) {
        click(addBtn);
        type(jobTitleField, jobName);
        type(jobDescription, descriptionText);
        type(noteField, noteText);
        click(saveBtn);
    }
}
