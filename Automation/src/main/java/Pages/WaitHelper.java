package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class WaitHelper {

    // check every half second until the element is shown (stop after the given seconds)
    public static void waitForElement(WebDriver driver, By locator, int seconds) throws InterruptedException {
        for (int i = 0; i < seconds * 2; ++i) {
            List<WebElement> elements = driver.findElements(locator);
            if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
                return;
            }
            Thread.sleep(500);
        }
    }
}