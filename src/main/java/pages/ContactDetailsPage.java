package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ContactDetailsPage extends BasePage {

    @FindBy(id = "edit-contact")
    private WebElement editButton;

    @FindBy(id = "delete")
    private WebElement deleteButton;

    @FindBy(id = "return")
    private WebElement returnButton;

    @FindBy(id = "firstName")
    private WebElement firstNameLabel;

    public ContactDetailsPage(WebDriver driver) {
        super(driver);
    }

    public void clickEdit() {
        click(editButton);
    }

    public void clickDelete() {
        click(deleteButton);
        driver.switchTo().alert().accept();
    }
    
    public void clickDeleteAndCancel() {
        click(deleteButton);
        driver.switchTo().alert().dismiss();
    }

    public void clickReturn() {
        click(returnButton);
    }

    public String getFirstName() {
        return readText(firstNameLabel);
    }
}
