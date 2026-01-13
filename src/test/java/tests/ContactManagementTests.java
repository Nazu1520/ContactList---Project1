package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utils.ExtentManager;

import java.time.Duration;

public class ContactManagementTests extends BaseTest {
	private String uniqueName = "user_" + System.currentTimeMillis();

	@Test(priority = 11)
	public void testAddContactSuccess() {
		loginShortcut("testuser_auto@example.com", "Password123");
		ContactListPage listPage = new ContactListPage(driver);
		listPage.clickAddContact();
		new AddContactPage(driver).fillContactDetails(uniqueName, "Doe", "1990-01-01", "johndoe@test.com", "1234567890",
				"123 St", "NY", "NY", "10001", "USA");
		new AddContactPage(driver).clickSubmit();
		boolean present = listPage.isContactPresent(uniqueName + " Doe");
		System.out.println("Actual Result: Is new contact present? " + present);
		Assert.assertTrue(present);
	}

	@Test(priority = 12)
	public void testAddContactMissingRequiredFields() {
		loginShortcut("testuser_auto@example.com", "Password123");
		new ContactListPage(driver).clickAddContact();
		AddContactPage addPage = new AddContactPage(driver);
		addPage.clickSubmit();
		String error = addPage.getErrorMessage();
		System.out.println("Actual Result: Field validation error - " + error);
		Assert.assertTrue(error.contains("firstName: Path `firstName` is required"));
	}

	@Test(priority = 13)
	public void testAddContactInvalidPhone() {
		loginShortcut("testuser_auto@example.com", "Password123");
		new ContactListPage(driver).clickAddContact();
		AddContactPage addPage = new AddContactPage(driver);
		addPage.fillContactDetails("Fail", "User", "1990-01-01", "fail@test.com", "abc", "", "", "", "", "");
		addPage.clickSubmit();
		String error = addPage.getErrorMessage();
		System.out.println("Actual Result: Phone validation error - " + error);
		Assert.assertTrue(error.contains("Phone number is invalid"));
	}

	@Test(priority = 14)
	public void testAddDuplicateContact() {
		testAddContactSuccess(); 
		new ContactListPage(driver).clickAddContact();
		AddContactPage addPage = new AddContactPage(driver);
		addPage.fillContactDetails(uniqueName, "Doe", "1990-01-01", "test@mail.com", "1234567890", "St", "NY", "NY",
				"123", "USA");
		addPage.clickSubmit();

		String url = driver.getCurrentUrl();
		boolean remainOnAddPage = url.contains("addContact");
		System.out.println("Actual Result: URL remain on add page for duplicate - " + remainOnAddPage);
		Assert.assertTrue(remainOnAddPage, "Application should stay on Add Contact page when entering a duplicate.");
	}

	@Test(priority = 15)
	public void testFormResetsAfterAdd() {
		testAddContactSuccess();
		new ContactListPage(driver).clickAddContact();
		String val = driver.findElement(By.id("firstName")).getAttribute("value");
		System.out.println("Actual Result: First Name input value after opening form - '" + val + "'");
		Assert.assertEquals(val, "");
	}

	@Test(priority = 16)
    public void testEditContactSuccess() {
        testAddContactSuccess();
        ContactListPage listPage = new ContactListPage(driver);
        listPage.clickContactByName(uniqueName + " Doe");
        
        new ContactDetailsPage(driver).clickEdit();
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
        
        driver.findElement(By.id("email")).clear();
        driver.findElement(By.id("email")).sendKeys("updated@example.com");
        driver.findElement(By.id("submit")).click();
        
        
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("email"), "updated@example.com"));
        
        String updatedMail = driver.findElement(By.id("email")).getText();
        System.out.println("Actual Result: Email after edit - " + updatedMail);
        
        Assert.assertEquals(updatedMail, "updated@example.com", "Email was not updated correctly in the UI.");
    }

	@Test(priority = 17)
	public void testEditCancel() {
		testAddContactSuccess();
		new ContactListPage(driver).clickContactByName(uniqueName + " Doe");
		new ContactDetailsPage(driver).clickEdit();
		new AddContactPage(driver).clickCancel();
		String name = new ContactDetailsPage(driver).getFirstName();
		System.out.println("Actual Result: Name after cancel edit - " + name);
		Assert.assertEquals(name, uniqueName);
	}

	@Test(priority = 18)
	public void testValidationDuringEdit() {
		loginShortcut("testuser_auto@example.com", "Password123");
		new ContactListPage(driver).clickContactByName(" Doe");
		new ContactDetailsPage(driver).clickEdit();
		driver.findElement(By.id("lastName")).clear();
		driver.findElement(By.id("submit")).click();
		String error = driver.findElement(By.id("error")).getText();
		System.out.println("Actual Result: Edit validation error - " + error);
		Assert.assertTrue(error.contains("lastName: Path `lastName` is required"));
	}

	@Test(priority = 19)
	public void testDeleteContact() {

		testAddContactSuccess();
		ContactListPage listPage = new ContactListPage(driver);
		listPage.clickContactByName(uniqueName + " Doe");

		org.openqa.selenium.support.ui.WebDriverWait wait = new org.openqa.selenium.support.ui.WebDriverWait(driver,
				java.time.Duration.ofSeconds(10));
		org.openqa.selenium.WebElement deleteBtn = wait
				.until(org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable(By.id("delete")));

		((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", deleteBtn);

		try {
			wait.until(org.openqa.selenium.support.ui.ExpectedConditions.alertIsPresent());
			org.openqa.selenium.Alert alert = driver.switchTo().alert();
			System.out.println("Actual Result: Deleting contact with alert - " + alert.getText());
			alert.accept();
		} catch (org.openqa.selenium.TimeoutException e) {

			System.out.println("Actual Result: Alert did not appear within 10s. Checking list status...");
		}

		driver.navigate().refresh();
		boolean present = listPage.isContactPresent(uniqueName + " Doe");

		System.out.println("Actual Result: Contact present after deletion? " + present);
		ExtentManager.getTest().info("Final contact presence check: " + present);

		Assert.assertFalse(present, "Contact should be removed from the list after deletion.");
	}

	@Test(priority = 20)
	public void testDeleteConfirmation() {
		testAddContactSuccess();
		new ContactListPage(driver).clickContactByName(uniqueName);
		driver.findElement(By.id("delete")).click();
		String alertText = driver.switchTo().alert().getText();
		System.out.println("Actual Result: Alert text - " + alertText);
		driver.switchTo().alert().dismiss();
		Assert.assertNotNull(alertText);
	}

	 @Test(priority = 21)
	    public void testPostDeletePersistence() {
	        testAddContactSuccess();
	        ContactListPage listPage = new ContactListPage(driver);
	        listPage.clickContactByName(uniqueName + " Doe");
	        
	       
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        org.openqa.selenium.WebElement deleteBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("delete")));
	        
	        
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", deleteBtn);
	        
	        try {
	            wait.until(ExpectedConditions.alertIsPresent());
	            driver.switchTo().alert().accept();
	        } catch (Exception e) {
	            System.out.println("Alert handled or not found, proceeding to verify deletion state.");
	        }
	        
	       
	        driver.navigate().refresh();
	        
	        boolean isPresent = listPage.isContactPresent(uniqueName + " Doe");
	        System.out.println("Actual Result: Contact absent after refresh? " + !isPresent);
	        
	      
	        Assert.assertFalse(isPresent, "Contact still persists in the list after refresh following deletion.");
	    }
}