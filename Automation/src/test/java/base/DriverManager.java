package base;

import Pages.HomePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class DriverManager {

    protected WebDriver driver;
    protected HomePage homePage;
    protected String homePageURL = "https://bstackdemo.com/";

    @BeforeClass
    protected void initDriver() {
        driver = new FirefoxDriver();
        homePage = new HomePage(driver);
        driver.manage().window().maximize();
    }

    protected WebDriver getDriver() {
        return driver;
    }

    protected void waitOpenNewPage() throws InterruptedException {
        Thread.sleep(500);
    }

    @BeforeMethod
    protected void openHomePage() throws InterruptedException {
        driver.manage().deleteAllCookies();
        driver.get(homePageURL);
        driver.navigate().refresh();
        waitOpenNewPage();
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