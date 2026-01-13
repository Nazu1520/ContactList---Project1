package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class ContactListPage extends BasePage {

    @FindBy(id = "logout")
    private WebElement logoutButton;

    @FindBy(id = "add-contact")
    private WebElement addContactButton;

    @FindBy(className = "contactTable")
    private WebElement contactTable;

    @FindBy(className = "contactTableBodyRow")
    private List<WebElement> contactRows;

    public ContactListPage(WebDriver driver) {
        super(driver);
    }

    public void logout() {
        click(logoutButton);
    }

    public void clickAddContact() {
        click(addContactButton);
    }

    public int getContactCount() {
        return contactRows.size();
    }

    public boolean isContactPresent(String name) {
        for (WebElement row : contactRows) {
            if (row.getText().contains(name)) {
                return true;
            }
        }
        return false;
    }

    public void clickContactByName(String name) {
        driver.findElement(By.xpath("//td[contains(text(), '" + name + "')]")).click();
    }
    
    public boolean isLogoutVisible() {
        return logoutButton.isDisplayed();
    }
}
