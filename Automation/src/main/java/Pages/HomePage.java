package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class HomePage {
    WebDriver driver;
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // locators
    private By signinButton     = By.cssSelector("#signin");
    private By favouritesButton = By.cssSelector("#favourites");
    private By ordersButton     = By.cssSelector("#orders");
    private By offersButton     = By.cssSelector("#offers");
    private By cartFlyoutButton = By.cssSelector(".bag.bag--float-cart-closed");
    private By cartQuantity     = By.cssSelector(".float-cart span .bag__quantity");
    private By appleVendor      = By.cssSelector("input[value='Apple'] + span.checkmark");
    private By samsungVendor    = By.cssSelector("input[value='Samsung'] + span.checkmark");
    private By googleVendor     = By.cssSelector("input[value='Google'] + span.checkmark");
    private By onePlusVendor    = By.cssSelector("input[value='OnePlus'] + span.checkmark");
    private By userNameText     = By.cssSelector(".username");
    private By productsFound    = By.cssSelector(".products-found");
    private By openCartDrawer   = By.cssSelector(".bag.bag--float-cart-closed");
    private By closeCartDrawer  = By.cssSelector(".float-cart__close-btn");
    private By productCard      = By.cssSelector(".shelf-item");
    private By favIcon          = By.cssSelector(".Button.clicked");
    private By imageThumb       = By.cssSelector(".shelf-item__thumb img");
    private By productTitle     = By.cssSelector(".shelf-item__title");
    private By productPrice     = By.cssSelector(".shelf-item__price .val b");
    private By addToCartButtons = By.cssSelector(".shelf-item__buy-btn");
    private By orderBy          = By.cssSelector(".sort select option");

    public void addToCartById(int id) {
        String select = "[id='" + id + "'] .shelf-item__buy-btn";
        driver.findElement(By.cssSelector(select)).click();
    }
    public void addToFavouritesById(int id) {
        String select = "[id='" + id + "'] .shelf-stopper .MuiButtonBase-root.MuiIconButton-root.Button";
        driver.findElement(By.cssSelector(select)).click();
    }

    // actions
    public List<WebElement> getAddToCartButtons() {
        return driver.findElements(addToCartButtons);
    }

    public List<WebElement> getProductsPrices() {
        return driver.findElements(productPrice);
    }

    public List<WebElement> getProductsTitles() {
        return driver.findElements(productTitle);
    }

    public List<WebElement> getOrderByOptions () {
        return driver.findElements(orderBy);
    }

    public CartDrawer openCartDrawer() {
        driver.findElement(openCartDrawer).click();
        return new CartDrawer(driver);
    }

    public void closeCartDrawer() {
        driver.findElement(closeCartDrawer).click();
    }

    public int getNumberOfFavouritesProducts() {
        return driver.findElements(favIcon).size();
    }

    public LoginPage clickOnSigninButton() {
        driver.findElement(signinButton).click();
        return new LoginPage(driver);
    }

    public FavouritesPage clickOnFavouritesButton() {
        driver.findElement(favouritesButton).click();
        return new FavouritesPage(driver);
    }

    public void clickOnOrdersButton() {
        driver.findElement(ordersButton).click();
    }

    public void clickOnOffersButton() {
        driver.findElement(offersButton).click();
    }

    public CartDrawer clickOnCartFlyoutButton() {
        driver.findElement(cartFlyoutButton).click();
        return new CartDrawer(driver);
    }

    public CartDrawer addToCartByNumberOfProducts(int numberOfProducts) {
        for (int i = 1; i <= numberOfProducts; ++i)
            addToCartById(i);
        return new CartDrawer(driver);
    }

    public void addToFavouritesByNumberOfProducts(int numberOfProducts) {
        for (int i = 1; i <= numberOfProducts; ++i)
            addToFavouritesById(i);
    }

    public List<WebElement> getThumbs() {
        return driver.findElements(imageThumb);
    }

    public List<WebElement> getFavourites() {
        return driver.findElements(favIcon);
    }

    public int getCartQuantity() {
        return Integer.parseInt(driver.findElement(cartQuantity).getText());
    }

    public void clickOnAppleVendor() {
        driver.findElement(appleVendor).click();
    }

    public void clickOnSamsungVendor() {
        driver.findElement(samsungVendor).click();
    }

    public void clickOnGoogleVendor() {
        driver.findElement(googleVendor).click();
    }

    public void clickOnOnePlusVendor() {
        driver.findElement(onePlusVendor).click();
    }
    // waits
    public void waitForSigninButton() throws InterruptedException {
        WaitHelper.waitForElement(driver, signinButton, 15);
    }

    public void waitForUserName() throws InterruptedException {
        WaitHelper.waitForElement(driver, userNameText, 15);
    }

    public void waitForProducts() throws InterruptedException {
        WaitHelper.waitForElement(driver, productCard, 15);
    }

//    public void waitForCheckoutButton() throws InterruptedException {
//        WaitHelper.waitForElement(driver, checkoutButton, 15);
//    }

    // checkout actions
//    public CheckoutPage clickOnCheckoutButton() {
//        driver.findElement(checkoutButton).click();
//        return new CheckoutPage(driver);
//    }

    // checkout getters
    public String getSigninButtonText() {
        return driver.findElement(signinButton).getText();
    }

    public String getUserName() {
        return driver.findElement(userNameText).getText();
    }

    public String getProductsFoundText() {
        return driver.findElement(productsFound).getText();
    }

    public int getProductsCount() {
        return driver.findElements(productCard).size();
    }

//    public boolean isCheckoutButtonDisplayed() {
//        List<WebElement> buttons = driver.findElements(checkoutButton);
//        return ! buttons.isEmpty() && buttons.get(0).isDisplayed();
//    }


}
