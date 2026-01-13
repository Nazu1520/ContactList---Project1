package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddContactPage extends BasePage {

    @FindBy(id = "firstName")
    private WebElement firstName;

    @FindBy(id = "lastName")
    private WebElement lastName;

    @FindBy(id = "birthdate")
    private WebElement birthdate;

    @FindBy(id = "email")
    private WebElement email;

    @FindBy(id = "phone")
    private WebElement phone;

    @FindBy(id = "street1")
    private WebElement street1;

    @FindBy(id = "city")
    private WebElement city;

    @FindBy(id = "stateProvince")
    private WebElement state;

    @FindBy(id = "postalCode")
    private WebElement postalCode;

    @FindBy(id = "country")
    private WebElement country;

    @FindBy(id = "submit")
    private WebElement submitButton;

    @FindBy(id = "cancel")
    private WebElement cancelButton;

    @FindBy(id = "error")
    private WebElement errorMessage;

    public AddContactPage(WebDriver driver) {
        super(driver);
    }

    public void fillContactDetails(String fName, String lName, String dob, String mail, String ph, String str, String cty, String st, String pc, String cntry) {
        writeText(firstName, fName);
        writeText(lastName, lName);
        writeText(birthdate, dob);
        writeText(email, mail);
        writeText(phone, ph);
        writeText(street1, str);
        writeText(city, cty);
        writeText(state, st);
        writeText(postalCode, pc);
        writeText(country, cntry);
    }

    public void clickSubmit() {
        click(submitButton);
    }
    
    public void clickCancel() {
        click(cancelButton);
    }

    public String getErrorMessage() {
        return readText(errorMessage);
    }
}
