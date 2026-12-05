package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ConfirmationPage {
    WebDriver driver;
    public ConfirmationPage(WebDriver driver) {
        this.driver = driver;
    }

    // locators
    private By confirmationMessage = By.cssSelector("#confirmation-message");
    private By allButtons          = By.cssSelector("button");
    private By downloadReceipt     = By.cssSelector("#downloadpdf");

    private WebElement getContinueShoppingButton() throws InterruptedException {
        // try for 10 seconds until continue shopping button is shown
        for (int i = 0; i < 20; ++i) {
            // get all buttons in the page
            List<WebElement> buttons = driver.findElements(allButtons);

            // search for continue shopping button (ignore capital or small letters)
            for (WebElement button : buttons) {
                if (button.getText().toLowerCase().contains("continue shopping")) {
                    return button;
                }
            }
            Thread.sleep(500);
        }
        return null;
    }

    // waits
    public void waitForConfirmation() throws InterruptedException {
        WaitHelper.waitForElement(driver, confirmationMessage, 15);
    }

    public void waitForDownloadReceiptLink() throws InterruptedException {
        WaitHelper.waitForElement(driver, downloadReceipt, 15);
    }

    // actions
    public HomePage clickOnContinueShoppingButton() throws InterruptedException {
        getContinueShoppingButton().click();
        return new HomePage(driver);
    }

    public void clickOnDownloadReceiptLink() {
        driver.findElement(downloadReceipt).click();
    }

    // getters
    public String getConfirmationMessage() {
        return driver.findElement(confirmationMessage).getText();
    }

    public boolean isConfirmationMessageExist() {
        return ! driver.findElements(confirmationMessage).isEmpty();
    }

    public boolean isContinueShoppingButtonExist() throws InterruptedException {
        return getContinueShoppingButton() != null;
    }

    public boolean isDownloadReceiptLinkDisplayed() {
        return driver.findElement(downloadReceipt).isDisplayed();
    }
}