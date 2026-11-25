package Authentication;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

public class Authentication {
    WebDriver driver = new FirefoxDriver();
    String url = "https://bstackdemo.com/";

    private List<String> getProductsImgSrc() {
        List<WebElement> images = driver.findElements(By.cssSelector(".shelf-item__thumb img"));
        List<String> imgSrc = new ArrayList<>();

        for (WebElement img : images) {
            imgSrc.add(img.getAttribute("src"));
        }
        return imgSrc;
    }

    private boolean isExistImages() {
        // get images from all products
        List<String> imgSrc = getProductsImgSrc();

        // check if all img srcLink not blank
        for (String srcLink : imgSrc) {
            if (srcLink == null || srcLink.trim().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private boolean isExistWishList() {
        // get products have clicked fav icon
        List<WebElement> favProducts = driver.findElements(By.cssSelector(".Button.clicked"));

        // check if already exist favorite products
        return ! favProducts.isEmpty();
    }

    private int getCartQuantity() {
        return Integer.parseInt(driver.findElement(By.cssSelector(".float-cart span .bag__quantity")).getText());
    }

    private void waitOpenNewPage() throws InterruptedException {
        Thread.sleep(2000);
    }

    @Test
    public void tcAuth001_successfulLoginWithImages() throws InterruptedException {
        // open home page
        driver.get(url);

        waitOpenNewPage();

        // click on sign in button
        driver.findElement(By.id("signin")).click();

        waitOpenNewPage();

        // write demouser in username field
        driver.findElement(By.id("username")).click();
        driver.findElement(By.cssSelector("#username input")).sendKeys("demouser", Keys.ENTER);

        // write testingisfun99 in password field
        driver.findElement(By.id("password")).click();
        driver.findElement(By.cssSelector("#password input")).sendKeys("testingisfun99", Keys.ENTER);

        // click on login
        driver.findElement(By.id("login-btn")).click();

        waitOpenNewPage();

        Assert.assertTrue(isExistImages(), "Image src is empty!");
    }

    @Test
    public void tcAuth002_successfulLoginWithOutImages() throws InterruptedException {
        // open home page
        driver.get(url);

        waitOpenNewPage();

        // click on sign in button
        driver.findElement(By.id("signin")).click();

        waitOpenNewPage();

        // write image_not_loading_user in username field
        driver.findElement(By.id("username")).click();
        driver.findElement(By.cssSelector("#username input")).sendKeys("image_not_loading_user", Keys.ENTER);

        // write testingisfun99 in password field
        driver.findElement(By.id("password")).click();
        driver.findElement(By.cssSelector("#password input")).sendKeys("testingisfun99", Keys.ENTER);

        // click on login
        driver.findElement(By.id("login-btn")).click();

        waitOpenNewPage();

        Assert.assertFalse(isExistImages(), "Image src is empty!");
    }

    @Test
    public void tcAuth003_successfulLoginWithExistingOrders() throws InterruptedException {
        // open home page
        driver.get(url);

        waitOpenNewPage();

        // click on sign in button
        driver.findElement(By.id("signin")).click();

        waitOpenNewPage();

        // write existing_orders_user in username field
        driver.findElement(By.id("username")).click();
        driver.findElement(By.cssSelector("#username input")).sendKeys("existing_orders_user", Keys.ENTER);

        // write testingisfun99 in password field
        driver.findElement(By.id("password")).click();
        driver.findElement(By.cssSelector("#password input")).sendKeys("testingisfun99", Keys.ENTER);

        // click on login
        driver.findElement(By.id("login-btn")).click();

        waitOpenNewPage();

        // check if cart quantity > 0
        Assert.assertTrue(getCartQuantity() > 0, "Cart not have existing orders");
    }

    @Test
    public void tcAuth004_successfulLoginWithExistingWishlist() throws InterruptedException {
        // open home page
        driver.get(url);

        waitOpenNewPage();

        // click on sign in button
        driver.findElement(By.id("signin")).click();

        waitOpenNewPage();

        // write fav_user in username field
        driver.findElement(By.id("username")).click();
        driver.findElement(By.cssSelector("#username input")).sendKeys("fav_user", Keys.ENTER);

        // write testingisfun99 in password field
        driver.findElement(By.id("password")).click();
        driver.findElement(By.cssSelector("#password input")).sendKeys("testingisfun99", Keys.ENTER);

        // click on login
        driver.findElement(By.id("login-btn")).click();

        waitOpenNewPage();

        // check if already exist favorite products
        Assert.assertTrue(isExistWishList(), "Not exist fav products");
    }

    @Test
    public void tcAuth005_failLoginWithLockedUser() throws InterruptedException {
        // open home page
        driver.get(url);

        waitOpenNewPage();

        // click on sign in button
        driver.findElement(By.id("signin")).click();

        waitOpenNewPage();

        // write locked_user in username field
        driver.findElement(By.id("username")).click();
        driver.findElement(By.cssSelector("#username input")).sendKeys("locked_user", Keys.ENTER);

        // write testingisfun99 in password field
        driver.findElement(By.id("password")).click();
        driver.findElement(By.cssSelector("#password input")).sendKeys("testingisfun99", Keys.ENTER);

        // click on login
        driver.findElement(By.id("login-btn")).click();

        // get message
        String message = driver.findElement(By.className("api-error")).getText();
        String apiError = "Your account has been locked.";

        // check if message shown and correct
        Assert.assertTrue(message.contains(apiError), "Api Error not shown");
    }

    @Test
    public void tcAuth006_failLoginWithBlankUserNameAndShowApiError() throws InterruptedException {
        // open home page
        driver.get(url);

        waitOpenNewPage();

        // click on sign in button
        driver.findElement(By.id("signin")).click();

        waitOpenNewPage();

        // write testingisfun99 in password field
        driver.findElement(By.id("password")).click();
        driver.findElement(By.cssSelector("#password input")).sendKeys("testingisfun99", Keys.ENTER);

        // click on login
        driver.findElement(By.id("login-btn")).click();

        // get message
        String message = driver.findElement(By.className("api-error")).getText();
        String apiError = "Invalid Username";

        // check if message shown and correct
        Assert.assertTrue(message.contains(apiError), "Api Error not shown");
    }

    @Test
    public void tcAuth007_failLoginWithInvalidUserNameAndShowApiError() throws InterruptedException {
        // open home page
        driver.get(url);

        waitOpenNewPage();

        // click on sign in button
        driver.findElement(By.id("signin")).click();

        waitOpenNewPage();

        // write this_invalid in username field
        driver.findElement(By.id("username")).click();
        driver.findElement(By.cssSelector("#username input")).sendKeys("this_invalid", Keys.ENTER);

        // write testingisfun99 in password field
        driver.findElement(By.id("password")).click();
        driver.findElement(By.cssSelector("#password input")).sendKeys("testingisfun99", Keys.ENTER);

        // click on login
        driver.findElement(By.id("login-btn")).click();

        // get message
        String message = driver.findElement(By.className("api-error")).getText();
        String apiError = "Invalid Username";

        // check if message shown and correct
        Assert.assertTrue(message.contains(apiError), "Api Error not shown");
    }

    @Test
    public void tcAuth008_failLoginWithInCorrectUserNameAndShowApiError() throws InterruptedException {
        // open home page
        driver.get(url);

        waitOpenNewPage();

        // click on sign in button
        driver.findElement(By.id("signin")).click();

        waitOpenNewPage();

        // write fav user in username field
        driver.findElement(By.id("username")).click();
        driver.findElement(By.cssSelector("#username input")).sendKeys("fav user", Keys.ENTER);

        // write testingisfun99 in password field
        driver.findElement(By.id("password")).click();
        driver.findElement(By.cssSelector("#password input")).sendKeys("testingisfun99", Keys.ENTER);

        // click on login
        driver.findElement(By.id("login-btn")).click();

        // get message
        String message = driver.findElement(By.className("api-error")).getText();
        String apiError = "Invalid Username";

        // check if message shown and correct
        Assert.assertTrue(message.contains(apiError), "Api Error not shown");
    }

    @Test
    public void tcAuth011_failLoginWithInvalidPasswordAndShowApiError() throws InterruptedException {
        // open home page
        driver.get(url);

        waitOpenNewPage();

        // click on sign in button
        driver.findElement(By.id("signin")).click();

        waitOpenNewPage();

        // write demouser in username field
        driver.findElement(By.id("username")).click();
        driver.findElement(By.cssSelector("#username input")).sendKeys("demouser", Keys.ENTER);

        // write testingisfun00 in password field
        driver.findElement(By.id("password")).click();
        driver.findElement(By.cssSelector("#password input")).sendKeys("testingisfun00", Keys.ENTER);

        // click on login
        driver.findElement(By.id("login-btn")).click();

        // get message
        String message = driver.findElement(By.className("api-error")).getText();
        String apiError = "Invalid Password";

        // check if message shown and correct
        Assert.assertTrue(message.contains(apiError), "Api Error not shown");
    }

    @Test
    public void tcAuth012_successfulLoginWithImagesTwoTimes() throws InterruptedException {
        // open home page
        driver.get(url);

        waitOpenNewPage();

        for(int i = 0; i < 2; ++i) {
            // click on sign in button
            driver.findElement(By.id("signin")).click();

            waitOpenNewPage();

            // write demouser in username field
            driver.findElement(By.id("username")).click();
            driver.findElement(By.cssSelector("#username input")).sendKeys("demouser", Keys.ENTER);

            // write testingisfun99 in password field
            driver.findElement(By.id("password")).click();
            driver.findElement(By.cssSelector("#password input")).sendKeys("testingisfun99", Keys.ENTER);


            // click on login
            driver.findElement(By.id("login-btn")).click();

            waitOpenNewPage();

            Assert.assertTrue(isExistImages(), "Image src is empty!");

            // click on log out button
            driver.findElement(By.id("signin")).click();
        }
    }

    @Test
    public void tcAuth013_successfulLoginWithImagesAndWithoutImages() throws InterruptedException {
        // open home page
        driver.get(url);

        waitOpenNewPage();

        String[] userNames = {"demouser", "fav_user"};
        for(int i = 0; i < 2; ++i) {
            // click on sign in
            driver.findElement(By.id("signin")).click();

            waitOpenNewPage();

            // write sequence username in username field
            driver.findElement(By.id("username")).click();
            driver.findElement(By.cssSelector("#username input")).sendKeys(userNames[i], Keys.ENTER);

            // write testingisfun99 in password field
            driver.findElement(By.id("password")).click();
            driver.findElement(By.cssSelector("#password input")).sendKeys("testingisfun99", Keys.ENTER);

            // click on login
            driver.findElement(By.id("login-btn")).click();

            waitOpenNewPage();

            Assert.assertTrue(isExistImages(), "Image src is empty!");

            // click on log out button
            driver.findElement(By.id("signin")).click();
        }
        Assert.assertTrue(isExistWishList(), "Not exist fav products");
    }

    @Test
    public void tcAuth014_failLoginWithBlankPasswordAndShowApiError() throws InterruptedException {
        // open home page
        driver.get(url);

        waitOpenNewPage();

        // click on sign in button
        driver.findElement(By.id("signin")).click();

        waitOpenNewPage();

        // write demouser in username field
        driver.findElement(By.id("username")).click();
        driver.findElement(By.cssSelector("#username input")).sendKeys("demouser", Keys.ENTER);

        // click on login
        driver.findElement(By.id("login-btn")).click();

        // get message
        String message = driver.findElement(By.className("api-error")).getText();
        String apiError = "Invalid Password";

        // check if message shown and correct
        Assert.assertTrue(message.contains(apiError), "Api Error not shown");
    }

//    @Test
//    public void tcAuth015_passwordIsDots() {
//
//    }

    @Test
    public void tcAuth016_verifyCartClearWhenLogout() throws InterruptedException {
        // open home page
        driver.get(url);

        waitOpenNewPage();

        // click on sign in button
        driver.findElement(By.id("signin")).click();

        waitOpenNewPage();

        // write demouser in username field
        driver.findElement(By.id("username")).click();
        driver.findElement(By.cssSelector("#username input")).sendKeys("demouser", Keys.ENTER);

        // write testingisfun99 in password field
        driver.findElement(By.id("password")).click();
        driver.findElement(By.cssSelector("#password input")).sendKeys("testingisfun99", Keys.ENTER);

        // click on login
        driver.findElement(By.id("login-btn")).click();

        waitOpenNewPage();

        // add product (id = 1) in cart
        driver.findElement(By.cssSelector(".shelf-item__buy-btn")).click();

        // check if cart quantity > 0
        Assert.assertTrue(getCartQuantity() > 0, "Cart not have existing orders");

        // click on logout button
        driver.findElement(By.id("signin")).click();

        // check if cart quantity is cleared
        Assert.assertTrue(getCartQuantity() == 0, "Cart not Cleared When Logout");
    }

    @Test
    public void tcAuth017_verifyRedirectionToSigningWhenPressOrdersWithoutLogging() throws InterruptedException {
        // open home page
        driver.get(url);

        waitOpenNewPage();

        // click on orders
        driver.findElement(By.id("orders")).click();

        waitOpenNewPage();


        String redirectionURL = "/signin";
        String currentURL = driver.getCurrentUrl();

        // check if current page is sign in page
        Assert.assertTrue(currentURL.contains(redirectionURL), "Not sign in page (TC017)");
    }

    @Test
    public void tcAuth018_cartQuantityUpdatedWhenReSigning() throws InterruptedException {
        // open home page
        driver.get(url);

        waitOpenNewPage();

        Integer beforeReSignin = -1, afterReSignin = -1;
        for(int i = 0; i < 2; ++i) {
            // click on sign in button
            driver.findElement(By.id("signin")).click();

            waitOpenNewPage();

            // write demouser in username field
            driver.findElement(By.id("username")).click();
            driver.findElement(By.cssSelector("#username input")).sendKeys("demouser", Keys.ENTER);

            // write testingisfun99 in password field
            driver.findElement(By.id("password")).click();
            driver.findElement(By.cssSelector("#password input")).sendKeys("testingisfun99", Keys.ENTER);

            // click on login
            driver.findElement(By.id("login-btn")).click();

            waitOpenNewPage();

            // add product (id = 1) in cart
            if (i == 0) driver.findElement(By.cssSelector(".shelf-item__buy-btn")).click();

            // set variables
            if (i == 1) {
                afterReSignin = getCartQuantity();
            } else {
                beforeReSignin = getCartQuantity();
            }

            // click on log out button
            driver.findElement(By.id("signin")).click();
        }
        Assert.assertTrue(afterReSignin == beforeReSignin, "Cart cleared when re Sign in");
    }
}
