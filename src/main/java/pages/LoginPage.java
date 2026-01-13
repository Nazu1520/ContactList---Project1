package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(id = "email")
    private WebElement emailInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "submit")
    private WebElement submitButton;

    @FindBy(id = "signup")
    private WebElement signupButton;

    @FindBy(id = "error")
    private WebElement errorMessage;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String email, String password) {
        writeText(emailInput, email);
        writeText(passwordInput, password);
        click(submitButton);
    }

    public void clickSignUp() {
        click(signupButton);
    }
    public String getPasswordInputType() {
        return passwordInput.getAttribute("type");
    }
    public String getErrorMessage() {
        return readText(errorMessage);
    }
    
    public boolean isLoginButtonDisplayed() {
        return submitButton.isDisplayed();
    }
}
