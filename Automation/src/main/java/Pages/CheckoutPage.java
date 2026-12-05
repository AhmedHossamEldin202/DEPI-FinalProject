package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CheckoutPage {
    WebDriver driver;
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    // locators
    private By firstNameInput  = By.cssSelector("#firstNameInput");
    private By lastNameInput   = By.cssSelector("#lastNameInput");
    private By addressInput    = By.cssSelector("#addressLine1Input");
    private By stateInput      = By.cssSelector("#provinceInput");
    private By postalCodeInput = By.cssSelector("#postCodeInput");
    private By submitButton    = By.cssSelector("#checkout-shipping-continue");
    private By allFields       = By.cssSelector("#firstNameInput, #lastNameInput, #addressLine1Input, #provinceInput, #postCodeInput");

    // waits
    public void waitForForm() throws InterruptedException {
        WaitHelper.waitForElement(driver, firstNameInput, 15);
    }

    // actions
    public void setFirstNameInput(String firstName) {
        driver.findElement(firstNameInput).sendKeys(firstName);
    }

    public void setLastNameInput(String lastName) {
        driver.findElement(lastNameInput).sendKeys(lastName);
    }

    public void setAddressInput(String address) {
        driver.findElement(addressInput).sendKeys(address);
    }

    public void setStateInput(String state) {
        driver.findElement(stateInput).sendKeys(state);
    }

    public void setPostalCodeInput(String postalCode) {
        driver.findElement(postalCodeInput).sendKeys(postalCode);
    }

    // fill all fields (empty value = leave the field empty)
    public void fillShippingForm(String firstName, String lastName, String address, String state, String postalCode) {
        if (!firstName.isEmpty()) setFirstNameInput(firstName);
        if (!lastName.isEmpty()) setLastNameInput(lastName);
        if (!address.isEmpty()) setAddressInput(address);
        if (!state.isEmpty()) setStateInput(state);
        if (!postalCode.isEmpty()) setPostalCodeInput(postalCode);
    }

    public ConfirmationPage clickOnSubmitButton() {
        driver.findElement(submitButton).click();
        return new ConfirmationPage(driver);
    }

    // getters
    public List<WebElement> getFields() {
        return driver.findElements(allFields);
    }

    public boolean isSubmitButtonDisplayed() {
        return driver.findElement(submitButton).isDisplayed();
    }
}