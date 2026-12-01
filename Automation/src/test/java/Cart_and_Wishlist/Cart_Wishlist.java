package Cart_and_Wishlist;

import Pages.CartDrawer;
import Pages.FavouritesPage;
import Pages.LoginPage;
import base.DriverManager;
import com.sun.source.tree.AssertTree;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Cart_Wishlist extends DriverManager {
    private void waitOpenNewPage() throws InterruptedException {
        Thread.sleep(500);
    }

    @Test
    public void tcCart001_successAddToCartWithoutLogin() {
        // click on add to cart
        homePage.addToCartByNumberOfProducts(1);
//        driver.findElement(By.cssSelector(".shelf-item__buy-btn")).click();

        // check
        Assert.assertTrue(homePage.getCartQuantity() > 0, "Cart not have existing orders");
    }

    @Test
    public void tcCart002_counterIncrement() {
        // click on add to cart
        homePage.addToCartByNumberOfProducts(2);
//        driver.findElement(By.cssSelector("[id='1'] .shelf-item__buy-btn")).click();
//        driver.findElement(By.cssSelector("[id='2'] .shelf-item__buy-btn")).click();

        // check
        Assert.assertTrue(homePage.getCartQuantity() == 2, "Cart not have existing orders");
    }

    @Test
    public void tcCart003_verifyCounterIncrementWithSameProduct() {
        // click on add to cart
        homePage.addToCartById(1);
        homePage.addToCartById(1);
//        driver.findElement(By.cssSelector("[id='1'] .shelf-item__buy-btn")).click();
//        driver.findElement(By.cssSelector("[id='1'] .shelf-item__buy-btn")).click();

        // check
        Assert.assertTrue(homePage.getCartQuantity() == 2, "Cart not have existing orders");
    }

    @Test
    public void tcCart004_verifyPriceIncrementWhenIncrementQuantity() throws InterruptedException {
        // click on add to cart
        CartDrawer cart = homePage.addToCartByNumberOfProducts(1);

        // click on + in flyout
        cart.incrementFirstItemQuantity(1);

        // check total price = q * original price
        int iq = cart.getFirstItemQuantity();
        float orgPrice = cart.getFirstItemPrice();
        float totalPrice = cart.getTotalPrice();

        Assert.assertTrue(totalPrice == iq * orgPrice);
    }

    @Test
    public void tcCart005_verifyPriceDecrementWhenDecrementQuantity() {
        // click on add to cart
        CartDrawer cart = homePage.addToCartByNumberOfProducts(1);

        // click on + in flyout 2 times (q = 3)
        cart.incrementFirstItemQuantity(2);

        // click on - in flyout (q = 2)
        cart.decrementFirstItemQuantity();

        // check total price = q * original price
        int q = cart.getFirstItemQuantity();
        float orgPrice = cart.getFirstItemPrice();
        float totalPrice = cart.getTotalPrice();
        Assert.assertTrue(totalPrice == q * orgPrice);
    }

//    @Test
//    public void tcCart006_

    @Test
    public void tcCart007_verifyItemDeletedWhenClickOnX() {
        // click on add to cart
        CartDrawer cart = homePage.addToCartByNumberOfProducts(1);

        // click on X to delete element
        cart.deleteFirstItem();

        Assert.assertTrue(homePage.getCartQuantity() == 0);
    }

    @Test
    public void tcCart008_verifyDisplayAddSomeProductsWhenCartHas0Item() {
        // click on cart
        CartDrawer cart = homePage.openCartDrawer();

        String actualResult = cart.getShelfEmptyMessage();
        String expResult    = "Add some products";
        Assert.assertTrue(actualResult.contains(expResult));
    }

    @Test
    public void tcCart010_verifyInstallmentUpdate() {
        // click on add to cart
        CartDrawer cart = homePage.addToCartByNumberOfProducts(1);

        float totalInstallmentBefore = cart.getTotalInstallment();

        // click on + in flyout
        cart.incrementFirstItemQuantity(1);

        float totalInstallmentAfter = cart.getTotalInstallment();

        Assert.assertTrue(totalInstallmentBefore < totalInstallmentAfter);
    }

    @Test
    public void tcCart011_verifyCloseFlyoutIsWork() throws InterruptedException {
        // click on cart
        homePage.openCartDrawer();

        // click on X close flyout
        homePage.closeCartDrawer();
    }

    @Test
    public void tcCart012_verifyCartStillUpdatedWhenRefresh() {
        // click on add to cart
        homePage.addToCartByNumberOfProducts(1);

        int before = homePage.getCartQuantity();

        driver.get(driver.getCurrentUrl());

        Assert.assertTrue(homePage.getCartQuantity() == before);
    }

    @Test
    public void tcCart013_verifyRedirectToSignInWhenAddToFavWhitoutLogin() throws InterruptedException {
        // click on fav icon
        homePage.addToFavouritesByNumberOfProducts(1);
//        driver.findElement(By.cssSelector(".MuiSvgIcon-root.Icon")).click();

        Thread.sleep(1000);

        String newUrl = driver.getCurrentUrl();

        Assert.assertTrue(newUrl.contains("signin"));
    }

    @Test
    public void tcCart014_verifyProductAddedToWishListWithLogin() throws InterruptedException {
        // login
        LoginPage login = homePage.clickOnSigninButton();
        waitOpenNewPage();
        login.setUserNameInput("demouser");
        login.setPasswordInput("testingisfun99");
        login.clickOnLoginButton();

        waitOpenNewPage();

        // add product to wish list
        homePage.addToFavouritesByNumberOfProducts(1);
    }

    @Test
    public void tcCart015_verifyWishListCounterUpdated() throws InterruptedException {
        // login
        LoginPage login = homePage.clickOnSigninButton();
        waitOpenNewPage();
        login.setUserNameInput("demouser");
        login.setPasswordInput("testingisfun99");
        login.clickOnLoginButton();

        waitOpenNewPage();

        // add 2 product to wish list
        homePage.addToFavouritesByNumberOfProducts(2);

        FavouritesPage fav = homePage.clickOnFavouritesButton();

        waitOpenNewPage();

        int num = fav.getNumberOfProducts();

        Assert.assertTrue(num == 2);
    }

    @Test
    public void tcCart019_verifyWishListStillUpdatedWhenRefresh() throws InterruptedException {
        // login
        LoginPage login = homePage.clickOnSigninButton();
        waitOpenNewPage();
        login.setUserNameInput("demouser");
        login.setPasswordInput("testingisfun99");
        login.clickOnLoginButton();

        // add product to wish list
        homePage.addToFavouritesByNumberOfProducts(1);

        driver.get(driver.getCurrentUrl());

        int numberOfFavouritesProducts = homePage.getNumberOfFavouritesProducts();

        Assert.assertTrue(numberOfFavouritesProducts > 0);
    }
}
