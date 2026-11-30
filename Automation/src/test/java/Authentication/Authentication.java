package Authentication;

import Pages.LoginPage;
import base.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

public class Authentication extends DriverManager {
    private List<String> getProductsImgSrc() {
        List<WebElement> images = homePage.getThumbs();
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
        List<WebElement> favProducts = homePage.getFavourites();

        // check if already exist favorite products
        return ! favProducts.isEmpty();
    }

    private void waitOpenNewPage() throws InterruptedException {
        Thread.sleep(500);
    }

    @Test
    public void tcAuth001_successfulLoginWithImages() throws InterruptedException {
        waitOpenNewPage();

        // click on sign in button
        LoginPage loginPage = homePage.clickOnSigninButton();

        waitOpenNewPage();

        // write demouser in username field
        loginPage.setUserNameInput("demouser");

        // write testingisfun99 in password field
        loginPage.setPasswordInput("testingisfun99");

        // click on login
        loginPage.clickOnLoginButton();

        waitOpenNewPage();

        Assert.assertTrue(isExistImages(), "Image src is empty!");
    }

    @Test
    public void tcAuth002_successfulLoginWithOutImages() throws InterruptedException {
        waitOpenNewPage();

        // click on sign in button
        LoginPage loginPage = homePage.clickOnSigninButton();

        waitOpenNewPage();

        // write image_not_loading_user in username field
        loginPage.setUserNameInput("image_not_loading_user");

        // write testingisfun99 in password field
        loginPage.setPasswordInput("testingisfun99");

        // click on login
        loginPage.clickOnLoginButton();

        waitOpenNewPage();

        Assert.assertFalse(isExistImages(), "Image src is empty!");
    }

    @Test
    public void tcAuth003_successfulLoginWithExistingOrders() throws InterruptedException {
        waitOpenNewPage();

        // click on sign in button
        LoginPage loginPage = homePage.clickOnSigninButton();

        waitOpenNewPage();

        // write existing_orders_user in username field
        loginPage.setUserNameInput("existing_orders_user");

        // write testingisfun99 in password field
        loginPage.setPasswordInput("testingisfun99");

        // click on login
        loginPage.clickOnLoginButton();

        waitOpenNewPage();

        // check if cart quantity > 0
        Assert.assertTrue(homePage.getCartQuantity() > 0, "Cart not have existing orders");
    }

    @Test
    public void tcAuth004_successfulLoginWithExistingWishlist() throws InterruptedException {
        waitOpenNewPage();

        // click on sign in button
        LoginPage loginPage = homePage.clickOnSigninButton();

        waitOpenNewPage();

        // write fav_user in username field
        loginPage.setUserNameInput("fav_user");

        // write testingisfun99 in password field
        loginPage.setPasswordInput("testingisfun99");

        // click on login
        loginPage.clickOnLoginButton();

        waitOpenNewPage();

        // check if already exist favorite products
        Assert.assertTrue(isExistWishList(), "Not exist fav products");
    }

    @Test
    public void tcAuth005_failLoginWithLockedUser() throws InterruptedException {
    waitOpenNewPage();

        // click on sign in button
        LoginPage loginPage = homePage.clickOnSigninButton();

        waitOpenNewPage();

        // write locked_user in username field
        loginPage.setUserNameInput("locked_user");

        // write testingisfun99 in password field
        loginPage.setPasswordInput("testingisfun99");

        // click on login
        loginPage.clickOnLoginButton();

        // get message
        String message = loginPage.getApiMessage();
        String apiError = "Your account has been locked.";

        // check if message shown and correct
        Assert.assertTrue(message.contains(apiError), "Api Error not shown");
    }

    @Test
    public void tcAuth006_failLoginWithBlankUserNameAndShowApiError() throws InterruptedException {
        waitOpenNewPage();

        // click on sign in button
        LoginPage loginPage = homePage.clickOnSigninButton();

        waitOpenNewPage();

        // write testingisfun99 in password field
        loginPage.setPasswordInput("testingisfun99");

        // click on login
        loginPage.clickOnLoginButton();

        // get message
        String message = loginPage.getApiMessage();
        String apiError = "Invalid Username";

        // check if message shown and correct
        Assert.assertTrue(message.contains(apiError), "Api Error not shown");
    }

    @Test
    public void tcAuth007_failLoginWithInvalidUserNameAndShowApiError() throws InterruptedException {
        waitOpenNewPage();

        // click on sign in button
        LoginPage loginPage = homePage.clickOnSigninButton();

        waitOpenNewPage();

        // write this_invalid in username field
        loginPage.setUserNameInput("this_invalid");

        // write testingisfun99 in password field
        loginPage.setPasswordInput("testingisfun99");

        // click on login
        loginPage.clickOnLoginButton();

        // get message
        String message = loginPage.getApiMessage();
        String apiError = "Invalid Username";

        // check if message shown and correct
        Assert.assertTrue(message.contains(apiError), "Api Error not shown");
    }

    @Test
    public void tcAuth008_failLoginWithInCorrectUserNameAndShowApiError() throws InterruptedException {
        waitOpenNewPage();

        // click on sign in button
        LoginPage loginPage = homePage.clickOnSigninButton();

        waitOpenNewPage();

        // write existing_orders_user in username field
        loginPage.setUserNameInput("fav user");

        // write testingisfun99 in password field
        loginPage.setPasswordInput("testingisfun99");

        // click on login
        loginPage.clickOnLoginButton();

        // get message
        String message = loginPage.getApiMessage();
        String apiError = "Invalid Username";

        // check if message shown and correct
        Assert.assertTrue(message.contains(apiError), "Api Error not shown");
    }

    @Test
    public void tcAuth011_failLoginWithInvalidPasswordAndShowApiError() throws InterruptedException {
        waitOpenNewPage();

        // click on sign in button
        LoginPage loginPage = homePage.clickOnSigninButton();

        waitOpenNewPage();

        // write existing_orders_user in username field
        loginPage.setUserNameInput("demouser");

        // write testingisfun99 in password field
        loginPage.setPasswordInput("testingisfun00");

        // click on login button
        loginPage.clickOnLoginButton();

        // get message
        String message = loginPage.getApiMessage();
        String apiError = "Invalid Password";

        // check if message shown and correct
        Assert.assertTrue(message.contains(apiError), "Api Error not shown");
    }

    @Test
    public void tcAuth012_successfulLoginWithImagesTwoTimes() throws InterruptedException {
        waitOpenNewPage();

        for (int i = 0; i < 2; ++i) {
            // click on sign in button
            LoginPage loginPage = homePage.clickOnSigninButton();

            waitOpenNewPage();

            // write demouser in username field
            loginPage.setUserNameInput("demouser");

            // write testingisfun99 in password field
            loginPage.setPasswordInput("testingisfun99");

            // click on login
            loginPage.clickOnLoginButton();

            waitOpenNewPage();

            Assert.assertTrue(isExistImages(), "Image src is empty!");

            // click on log out button
            homePage.clickOnSigninButton();
        }
    }

    @Test
    public void tcAuth013_successfulLoginWithImagesAndWithoutImages() throws InterruptedException {
        waitOpenNewPage();

        String[] userNames = {"demouser", "fav_user"};
        for (int i = 0; i < 2; ++i) {
            // click on sign in
            LoginPage loginPage = homePage.clickOnSigninButton();

            waitOpenNewPage();

            // write sequence username in username field
            loginPage.setUserNameInput(userNames[i]);

            // write testingisfun99 in password field
            loginPage.setPasswordInput("testingisfun99");

            // click on login
            loginPage.clickOnLoginButton();

            waitOpenNewPage();

            Assert.assertTrue(isExistImages(), "Image src is empty!");

            // click on log out button
            homePage.clickOnSigninButton();
        }
        Assert.assertTrue(isExistWishList(), "Not exist fav products");
    }

    @Test
    public void tcAuth014_failLoginWithBlankPasswordAndShowApiError() throws InterruptedException {
        waitOpenNewPage();

        // click on sign in button
        LoginPage loginPage = homePage.clickOnSigninButton();

        waitOpenNewPage();

        // write demouser in username field
        loginPage.setUserNameInput("demouser");

        // click on login
        loginPage.clickOnLoginButton();

        // get message
        String message = loginPage.getApiMessage();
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
        waitOpenNewPage();

        // click on sign in button
        LoginPage loginPage = homePage.clickOnSigninButton();

        waitOpenNewPage();

        // write demouser in username field
        loginPage.setUserNameInput("demouser");

        // write testingisfun99 in password field
        loginPage.setPasswordInput("testingisfun99");

        // click on login
        loginPage.clickOnLoginButton();

        waitOpenNewPage();

        // add product (id = 1) in cart
        homePage.addToCartByNumberOfProducts(1);

        // check if cart quantity > 0
        Assert.assertTrue(homePage.getCartQuantity() > 0, "Cart not have existing orders");

        // click on logout button
        homePage.clickOnSigninButton();

        // check if cart quantity is cleared
        Assert.assertTrue(homePage.getCartQuantity() == 0, "Cart not Cleared When Logout");
    }

    @Test
    public void tcAuth017_verifyRedirectionToSigningWhenPressOrdersWithoutLogging() throws InterruptedException {
        waitOpenNewPage();

        // click on orders
        homePage.clickOnOrdersButton();

        waitOpenNewPage();

        String redirectionURL = "/signin";
        String currentURL = driver.getCurrentUrl();

        // check if current page is sign in page
        Assert.assertTrue(currentURL.contains(redirectionURL), "Not sign in page (TC017)");
    }

    @Test
    public void tcAuth018_cartQuantityUpdatedWhenReSigning() throws InterruptedException {
        waitOpenNewPage();

        Integer beforeReSignin = -1, afterReSignin = -1;
        for (int i = 0; i < 2; ++i) {
            // click on sign in button
            LoginPage loginPage = homePage.clickOnSigninButton();

            waitOpenNewPage();

            // write demouser in username field
            loginPage.setUserNameInput("demouser");

            // write testingisfun99 in password field
            loginPage.setPasswordInput("testingisfun99");

            // click on login
            loginPage.clickOnLoginButton();

            waitOpenNewPage();

            // add product (id = 1) in cart
            if (i == 0) homePage.addToCartByNumberOfProducts(1);

            // set variables
            if (i == 1) {
                afterReSignin = homePage.getCartQuantity();
            } else {
                beforeReSignin = homePage.getCartQuantity();
            }

            // click on log out button
            homePage.clickOnSigninButton();
        }
        Assert.assertTrue(afterReSignin == beforeReSignin, "Cart cleared when re Sign in");
    }
}
