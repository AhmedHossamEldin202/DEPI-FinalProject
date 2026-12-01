package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartDrawer {
    WebDriver driver;
    public CartDrawer(WebDriver driver) {
        this.driver = driver;
    }

    // locators
    private By shelfEmpty           = By.cssSelector(".shelf-empty");
    private By incrementQuantity    = By.xpath("//button[@class='change-product-button' and text()='+']");
    private By decrementQuantity    = By.xpath("//button[@class='change-product-button' and text()='-']");
    private By deleteFirstItem      = By.cssSelector(".shelf-item__del");
    private By productDescription   = By.cssSelector(".desc");
    private By productPrice         = By.cssSelector(".shelf-item__price p");
    private By totalPrice           = By.cssSelector(".sub-price__val");
    private By installmentDetails   = By.cssSelector(".sub-price__installment span");
    private By checkoutButton = By.cssSelector(".buy-btn");   // must be in cart drawer not home


    // actions
    public String getShelfEmptyMessage() {
        return driver.findElement(shelfEmpty).getText();
    }

    public void incrementFirstItemQuantity(int num) {
        for (int i = 0; i < num; ++i)
            driver.findElement(incrementQuantity).click();
    }

    public void incrementQuantityByIndex(int idx) {
        driver.findElements(incrementQuantity).get(idx).click();
    }

    public void decrementFirstItemQuantity() {
        driver.findElement(decrementQuantity).click();
    }

    public void decrementQuantityByIndex(int idx) {
        driver.findElements(decrementQuantity).get(idx).click();
    }

    public void deleteFirstItem() {
        driver.findElement(deleteFirstItem).click();
    }

    public void deleteItemByIndex(int idx) {
        String select = ".shelf-item:nth-child(" + idx + ") .shelf-item__del";
        driver.findElement(By.cssSelector(select)).click();
    }

    public int getFirstItemQuantity() {
        String desc = driver.findElement(productDescription).getText();
        return Integer.parseInt(desc.substring(desc.indexOf(":") + 2).trim());
    }

    public int getItemQuantityByIndex(int idx) {
        String select = ".shelf-item:nth-child(" + idx + ") .desc";
        String desc = driver.findElement(By.cssSelector(select)).getText();
        return Integer.parseInt(desc.substring(desc.indexOf(":") + 2).trim());
    }

    public float getFirstItemPrice() {
        String desc = driver.findElement(productPrice).getText();
        return Float.parseFloat(desc.substring(desc.indexOf("$") + 2).trim());
    }

    public float getItemPriceByIndex(int idx) {
        String select = ".shelf-item:nth-child(" + idx + ") .shelf-item__price p";
        String desc = driver.findElement(By.cssSelector(select)).getText();
        return Float.parseFloat(desc.substring(desc.indexOf("$") + 2).trim());
    }

    public float getTotalPrice() {
        String price = driver.findElement(totalPrice).getText();
        return Float.parseFloat(price.substring(price.indexOf("$") + 2));
    }

    public float getTotalInstallment() {
        String price = driver.findElement(installmentDetails).getText();
        return Float.parseFloat(price.substring(price.indexOf("$") + 2).trim());
    }

    public CheckoutPage clickOnCheckoutButton() {
        driver.findElement(checkoutButton).click();
        return new CheckoutPage(driver);
    }

    public boolean isCheckoutButtonDisplayed() {
        List<WebElement> buttons = driver.findElements(checkoutButton);
        return ! buttons.isEmpty() && buttons.get(0).isDisplayed();
    }
}
