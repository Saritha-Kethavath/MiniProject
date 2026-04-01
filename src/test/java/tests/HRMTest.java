package tests;

import base.BaseTest;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.JobPage;
import pages.LoginPage;
import utils.ConfigReader;
import utils.ExcelUtils;

import java.time.Duration;

public class HRMTest extends BaseTest {

    @Test
    public void testHRMFlow() {

        try {

            String path = ConfigReader.getProperty("excelPath");

            String username = ExcelUtils.getCellData(path, 1, 0);
            String password = ExcelUtils.getCellData(path, 1, 1);

            String jobTitle = ExcelUtils.getCellData(path, 1, 2);
            String description = ExcelUtils.getCellData(path, 1, 3);
            String note = ExcelUtils.getCellData(path, 1, 4);

            System.out.println("Username: " + username);
            System.out.println("Password: " + password);

            LoginPage login = new LoginPage(driver);

            Assert.assertTrue(login.isLoginEnabled(), "Login button not enabled");

            login.login(username, password);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(d -> driver.getCurrentUrl().contains("dashboard"));

            DashboardPage dashboard = new DashboardPage(driver);
            Assert.assertTrue(dashboard.verifyURL(), "URL does not contain dashboard");

            JobPage job = new JobPage(driver);
            job.navigateToJob();
            job.addJob(jobTitle, description, note);

            System.out.println("Test Passed Successfully");

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Test Failed");
        }
    }
}