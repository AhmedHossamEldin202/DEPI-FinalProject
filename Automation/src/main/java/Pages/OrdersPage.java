package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrdersPage {
    WebDriver driver;
    public OrdersPage(WebDriver driver) {
        this.driver = driver;
    }

    // locators
    private By orderItem = By.cssSelector(".order");

    // waits (stop after 8 seconds if there are no orders)
    public void waitForOrders() throws InterruptedException {
        WaitHelper.waitForElement(driver, orderItem, 8);
    }

    // getters
    public int getOrdersCount() {
        return driver.findElements(orderItem).size();
    }
}