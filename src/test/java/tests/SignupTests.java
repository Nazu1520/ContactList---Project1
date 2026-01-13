package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import java.util.Random;

public class SignupTests extends BaseTest {
    @Test(priority = 6)
    public void testSuccessfulSignup() throws InterruptedException {
        new LoginPage(driver).clickSignUp();
        String randomEmail = "user" + new Random().nextInt(10000) + "@test.com";
        new SignupPage(driver).register("Auto", "User", randomEmail, "Password123");
        Thread.sleep(2000);
        String url = driver.getCurrentUrl();
        System.out.println("Actual Result: Current URL after signup - " + url);
        Assert.assertTrue(url.contains("contactList"));
    }

    @Test(priority = 7)
    public void testSignupDuplicateEmail() {
        new LoginPage(driver).clickSignUp();
        SignupPage signupPage = new SignupPage(driver);
        signupPage.register("Auto", "User", "testuser_auto@example.com", "Password123");
        String error = signupPage.getErrorMessage();
        System.out.println("Actual Result: Duplicate email error - " + error);
        Assert.assertTrue(error.contains("Email address is already in use"));
    }

    @Test(priority = 8)
    public void testSignupMissingFields() {
        new LoginPage(driver).clickSignUp();
        SignupPage signupPage = new SignupPage(driver);
        signupPage.register("", "", "", "");
        String error = signupPage.getErrorMessage();
        System.out.println("Actual Result: Missing fields validation - " + error);
        Assert.assertTrue(error.contains("User validation failed"));
    }
    
    @Test(priority = 9)
    public void testPasswordMismatch() {
        new LoginPage(driver).clickSignUp();
        SignupPage signupPage = new SignupPage(driver);
        signupPage.register("Test", "User", "mismatch@test.com", "Pass1");
        String error = signupPage.getErrorMessage();
        System.out.println("Actual Result: Password length error - " + error);
        Assert.assertTrue(error.contains("shorter than the minimum allowed length"));
    }

    @Test(priority = 10)
    public void testEmailFormatValidation() {
        new LoginPage(driver).clickSignUp();
        SignupPage signupPage = new SignupPage(driver);
        signupPage.register("Test", "User", "name@name", "Password123");
        String error = signupPage.getErrorMessage();
        System.out.println("Actual Result: Invalid email format error - " + error);
        Assert.assertTrue(error.contains("Email is invalid"));
    }
}