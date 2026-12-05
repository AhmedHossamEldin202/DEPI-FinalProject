package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FavouritesPage {
    WebDriver driver;
    public FavouritesPage(WebDriver driver) {
        this.driver = driver;
    }

    // locator
    private By productsFound = By.cssSelector(".products-found > h3");

    // actions
    public int getNumberOfProducts() {
        String text = driver.findElement(productsFound).getText();
        return Integer.parseInt(text.substring(0, text.indexOf('P')).trim());
    }
}
