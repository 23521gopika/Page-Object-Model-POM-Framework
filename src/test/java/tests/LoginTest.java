package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    private static final String URL = "https://www.saucedemo.com";

    @Test(priority = 1, description = "Valid login redirects to dashboard")
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateTo(URL);

        DashboardPage dashboard = loginPage.login("standard_user", "secret_sauce");

        Assert.assertTrue(dashboard.isLoaded(),
                "Dashboard did not load after login");
        Assert.assertEquals(dashboard.getTitle(), "Products");
    }

    @Test(priority = 2, description = "Invalid login shows error")
    public void testInvalidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateTo(URL);
        loginPage.enterUsername("wrong_user");
        loginPage.enterPassword("wrong_pass");
        loginPage.clickLogin();

        String error = loginPage.getErrorMessage();
        System.out.println("Error message: " + error);

        Assert.assertTrue(
                error.contains("do not match") || error.contains("incorrect"),
                "Error message not shown. Got: " + error);
    }

    @Test(priority = 3, description = "Empty fields shows error")
    public void testEmptyFieldsLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateTo(URL);
        loginPage.clickLogin();

        String error = loginPage.getErrorMessage();
        System.out.println("Error message: " + error);

        Assert.assertTrue(
                error.contains("Username is required") || error.contains("required"),
                "Empty validation not shown. Got: " + error);
    }
}