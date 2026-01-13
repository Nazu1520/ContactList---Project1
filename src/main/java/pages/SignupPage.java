package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SignupPage extends BasePage {

    @FindBy(id = "firstName")
    private WebElement firstNameInput;

    @FindBy(id = "lastName")
    private WebElement lastNameInput;

    @FindBy(id = "email")
    private WebElement emailInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "submit")
    private WebElement submitButton;

    @FindBy(id = "cancel")
    private WebElement cancelButton;

    @FindBy(id = "error")
    private WebElement errorMessage;

    public SignupPage(WebDriver driver) {
        super(driver);
    }

    public void register(String fName, String lName, String email, String pwd) {
        writeText(firstNameInput, fName);
        writeText(lastNameInput, lName);
        writeText(emailInput, email);
        writeText(passwordInput, pwd);
        click(submitButton);
    }

    public void clickCancel() {
        click(cancelButton);
    }

    public String getErrorMessage() {
        return readText(errorMessage);
    }
}
