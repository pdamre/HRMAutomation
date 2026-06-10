package testClassesExecution;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import base.HomePage;
import base.LoginPage;

public class HomePageTest extends BaseClass {

    @Test
    public void verifyAdminTab() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);

        HomePage homePage = loginPage.hRMLogIn(rec.getUsername(), rec.getPassword());
        homePage.clickAdminTab("pavan");

        boolean isDisplayed = homePage.checkUsernameLabel();
        Assert.assertTrue(isDisplayed, "Username label is not displayed on Login Page");

    }

}
