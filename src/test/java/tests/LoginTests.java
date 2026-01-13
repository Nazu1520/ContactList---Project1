package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utils.ExtentManager;

public class LoginTests extends BaseTest {
    @Test(priority = 1)
    public void testSuccessfulLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("testuser_auto@example.com", "Password123");
        ContactListPage contactList = new ContactListPage(driver);
        boolean isVisible = contactList.isLogoutVisible();
        System.out.println("Actual Result: Logout button visibility is " + isVisible);
        ExtentManager.getTest().info("Verified logout visibility: " + isVisible);
        Assert.assertTrue(isVisible);
    }

    @Test(priority = 2)
    public void testLoginInvalidCredentials() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("invalid@example.com", "WrongPass");
        String error = loginPage.getErrorMessage();
        System.out.println("Actual Result: Error message is - " + error);
        ExtentManager.getTest().info("Error message caught: " + error);
        Assert.assertEquals(error, "Incorrect username or password");
    }

    @Test(priority = 3)
    public void testLoginEmptyFields() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", "");
        String error = loginPage.getErrorMessage();
        System.out.println("Actual Result: Error for empty fields is - " + error);
        Assert.assertEquals(error, "Incorrect username or password");
    }

    @Test(priority = 4)
    public void testLoginInvalidEmailFormat() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("user.com", "Password123");
        String error = loginPage.getErrorMessage();
        System.out.println("Actual Result: Invalid email format handled with error: " + error);
        Assert.assertTrue(error.length() > 0);
    }

    @Test(priority = 5)
    public void testPasswordFieldMasking() {
        LoginPage loginPage = new LoginPage(driver);
        String type = loginPage.getPasswordInputType();
        System.out.println("Actual Result: Password field type attribute is - " + type);
        Assert.assertEquals(type, "password");
    }
}