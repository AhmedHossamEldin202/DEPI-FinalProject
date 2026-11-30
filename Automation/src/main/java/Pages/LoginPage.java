package Pages;

import io.cucumber.java.zh_cn.假如;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // locators
    private By userNameLabel = By.cssSelector("#username");
    private By userNameInput = By.cssSelector("#username input");
    private By passwordLabel = By.cssSelector("#password");
    private By passwordInput = By.cssSelector("#password input");
    private By loginButton   = By.cssSelector("#login-btn");
    private By apiMessage    = By.cssSelector(".api-error");

    // actions
    public void setUserNameInput(String username) {
        driver.findElement(userNameLabel).click();
        driver.findElement(userNameInput).sendKeys(username, Keys.ENTER);
    }

    public void setPasswordInput(String password) {
        driver.findElement(passwordLabel).click();
        driver.findElement(passwordInput).sendKeys(password, Keys.ENTER);
    }

    public void clickOnLoginButton() {
        driver.findElement(loginButton).click();
    }

    public String getApiMessage() {
        return driver.findElement(apiMessage).getText();
    }

    // waits
    public void waitForLoginForm() throws InterruptedException {
        WaitHelper.waitForElement(driver, userNameLabel, 15);
    }
}
