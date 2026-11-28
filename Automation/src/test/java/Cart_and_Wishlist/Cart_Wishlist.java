package Cart_and_Wishlist;

import base.DriverManager;
import com.sun.source.tree.AssertTree;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Cart_Wishlist extends DriverManager {

    private int getCartQuantity() {
        return Integer.parseInt(driver.findElement(By.cssSelector(".float-cart span .bag__quantity")).getText());
    }

    private void waitOpenNewPage() throws InterruptedException {
        Thread.sleep(500);
    }

    @Test
    public void tcCart001_successAddToCartWithoutLogin() {
        // click on add to cart
        driver.findElement(By.cssSelector(".shelf-item__buy-btn")).click();

        // check
        Assert.assertTrue(getCartQuantity() > 0, "Cart not have existing orders");
    }

    @Test
    public void tcCart002_counterIncrement() {
        // click on add to cart
        driver.findElement(By.cssSelector("[id='1'] .shelf-item__buy-btn")).click();
        driver.findElement(By.cssSelector("[id='2'] .shelf-item__buy-btn")).click();

        // check
        Assert.assertTrue(getCartQuantity() == 2, "Cart not have existing orders");
    }

    @Test
    public void tcCart003_verifyCounterIncrementWithSameProduct() {
        // click on add to cart
        driver.findElement(By.cssSelector("[id='1'] .shelf-item__buy-btn")).click();
        driver.findElement(By.cssSelector("[id='1'] .shelf-item__buy-btn")).click();

        // check
        Assert.assertTrue(getCartQuantity() == 2, "Cart not have existing orders");
    }

    @Test
    public void tcCart004_verifyPriceIncrementWhenIncrementQuantity() {
        // click on add to cart
        driver.findElement(By.cssSelector("[id='1'] .shelf-item__buy-btn")).click();

        // click on + in flyout
        driver.findElement(By.xpath("//button[@class='change-product-button' and text()='+']")).click();

        // check total price = q * original price
        boolean q = driver.findElement(By.cssSelector(".desc")).getText().contains("2");

        String orgPriceText = driver.findElement(By.cssSelector("[id='1'] .shelf-item__price .val")).getText();
        float orgPrice = Float.parseFloat(orgPriceText.replace("$", "").trim());

        String totalPriceText = driver.findElement(By.cssSelector(".sub-price__val")).getText();
        float totalPrice = Float.parseFloat(totalPriceText.replace("$", "").trim());;

        Assert.assertTrue(q && totalPrice == 2 * orgPrice);
    }

    @Test
    public void tcCart005_verifyPriceDecrementWhenDecrementQuantity() {
        // click on add to cart
        driver.findElement(By.cssSelector("[id='1'] .shelf-item__buy-btn")).click();

        // click on + in flyout 2 times (q = 3)
        driver.findElement(By.xpath("//button[@class='change-product-button' and text()='+']")).click();
        driver.findElement(By.xpath("//button[@class='change-product-button' and text()='+']")).click();

        // click on - in flyout (q = 2)
        driver.findElement(By.xpath("//button[@class='change-product-button' and text()='-']")).click();

        // check total price = q * original price
        boolean q = driver.findElement(By.cssSelector(".desc")).getText().contains("2");
        float orgPrice = Float.parseFloat(driver.findElement(By.cssSelector("[id='1'] .shelf-item__price .val")).getText().replace("$", "").trim());
        float totalPrice = Float.parseFloat(driver.findElement(By.cssSelector(".sub-price__val")).getText().replace("$", "").trim());
        Assert.assertTrue(q && totalPrice == 2 * orgPrice);
    }

//    @Test
//    public void tcCart006_

    @Test
    public void tcCart007_verifyItemDeletedWhenClickOnX() {
        // click on add to cart
        driver.findElement(By.cssSelector("[id='1'] .shelf-item__buy-btn")).click();

        // click on X to delete element
        driver.findElement(By.cssSelector(".shelf-item__del")).click();

        Assert.assertTrue(getCartQuantity() == 0);
    }

    @Test
    public void tcCart008_verifyDisplayAddSomeProductsWhenCartHas0Item() {
        // click on cart
        driver.findElement(By.cssSelector(".bag.bag--float-cart-closed")).click();

        String actualResult = driver.findElement(By.cssSelector(".shelf-empty")).getText();
        String expResult    = "Add some products";
        Assert.assertTrue(actualResult.contains(expResult));
    }

    @Test
    public void tcCart010_verifyInstallmentUpdate() {
        // click on add to cart
        driver.findElement(By.cssSelector("[id='1'] .shelf-item__buy-btn")).click();

        WebElement textEle = driver.findElement(By.cssSelector(".sub-price__installment span"));
        String text = textEle.getText();
        float installmentPriceBefore = Float.parseFloat(textEle.getText().substring(text.indexOf("$") + 2).trim());

        // click on + in flyout
        text = textEle.getText();
        driver.findElement(By.xpath("//button[@class='change-product-button' and text()='+']")).click();

        float installmentPriceAfter = Float.parseFloat(textEle.getText().substring(text.indexOf("$") + 2).trim());

        Assert.assertTrue(installmentPriceBefore < installmentPriceAfter);
    }

    @Test
    public void tcCart011_verifyCloseFlyoutIsWork() throws InterruptedException {
        // click on cart
        driver.findElement(By.cssSelector(".bag.bag--float-cart-closed")).click();

        Thread.sleep(3000);
        // click on X close flyout
        driver.findElement(By.cssSelector(".float-cart__close-btn")).click();
//        Thread.sleep(1000);
    }

    @Test
    public void tcCart012_verifyCartStillUpdatedWhenRefresh() {
        // click on add to cart
        driver.findElement(By.cssSelector("[id='1'] .shelf-item__buy-btn")).click();

        int before = getCartQuantity();

        driver.get(driver.getCurrentUrl());

        Assert.assertTrue(getCartQuantity() == before);
    }

    @Test
    public void tcCart013_verifyRedirectToSignInWhenAddToFavWhitoutLogin() throws InterruptedException {
        // click on fav icon
        driver.findElement(By.cssSelector(".MuiSvgIcon-root.Icon")).click();

        Thread.sleep(1000);

        String newUrl = driver.getCurrentUrl();

        Assert.assertTrue(newUrl.contains("signin"));
    }

    @Test
    public void tcCart014_verifyProductAddedToWishListWithLogin() throws InterruptedException {
        // login
        driver.findElement(By.id("signin")).click();

        waitOpenNewPage();

        driver.findElement(By.id("username")).click();
        driver.findElement(By.cssSelector("#username input")).sendKeys("demouser", Keys.ENTER);

        driver.findElement(By.id("password")).click();
        driver.findElement(By.cssSelector("#password input")).sendKeys("testingisfun99", Keys.ENTER);

        driver.findElement(By.id("login-btn")).click();

        waitOpenNewPage();

        // add product to wish list
        driver.findElement(By.cssSelector(".MuiSvgIcon-root.Icon")).click();
    }

//    @Test
//    public void tcCart015_verifyWishListCounterUpdated() throws InterruptedException {
//        waitOpenNewPage();
//        // add 2 product to wish list
//        driver.findElement(By.cssSelector("[id='1'] .MuiSvgIcon-root.Icon")).click();
//        driver.findElement(By.cssSelector("[id='2'] .MuiSvgIcon-root.Icon")).click();
//
////        driver.findElement(By.xpath("//a[@href='/favourites']")).click();
//
//        waitOpenNewPage();
//
//        int num = driver.findElement(By.cssSelector(".products-found > h3")).getText().charAt(0) - '0';
//
//        Assert.assertTrue(num == 2);
//    }

    @Test
    public void tcCart019_verifyWishListStillUpdatedWhenRefresh() throws InterruptedException {
        // add product to wish list
        driver.findElement(By.cssSelector(".MuiButtonBase-root.MuiIconButton-root.Button")).click();

        driver.get(driver.getCurrentUrl());

        String turn = driver.findElement(By.cssSelector(".MuiButtonBase-root.MuiIconButton-root.Button"))
                            .getAttribute("class");

        Assert.assertTrue(turn.contains("clicked"));
    }
}
