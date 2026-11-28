package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class DriverManager {

    protected WebDriver driver;
    protected String homePageURL = "https://bstackdemo.com/";

    @BeforeClass
    protected void initDriver() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
    }

    protected WebDriver getDriver() {
        return driver;
    }

    @BeforeMethod
    protected void openHomePage() {
        driver.get(homePageURL);
    }

    @AfterClass
    protected void quitDriver()
    {
        if (driver != null)
        {
            driver.quit();
            driver = null;
        }
    }
}