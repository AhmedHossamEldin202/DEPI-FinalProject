package Checkout;

import base.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class Checkout extends DriverManager {

    private void waitOpenNewPage() throws InterruptedException {
        Thread.sleep(1000);
    }

    private void waitForElement(By locator, int seconds) throws InterruptedException {
        // check every half second until the element is shown (stop after the given seconds)
        for (int i = 0; i < seconds * 2; ++i) {
            List<WebElement> elements = driver.findElements(locator);
            if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
                return;
            }
            Thread.sleep(500);
        }
    }

    private int getCartQuantity() {
        return Integer.parseInt(driver.findElement(By.cssSelector(".float-cart span .bag__quantity")).getText());
    }

    private boolean isExistConfirmation() {
        // check if confirmation message shown
        List<WebElement> confirmation = driver.findElements(By.id("confirmation-message"));
        return ! confirmation.isEmpty();
    }

    private WebElement getContinueShoppingButton() throws InterruptedException {
        // try for 10 seconds until continue shopping button is shown
        for (int i = 0; i < 20; ++i) {
            // get all buttons in the page
            List<WebElement> buttons = driver.findElements(By.cssSelector("button"));

            // search for continue shopping button (ignore capital or small letters)
            for (WebElement button : buttons) {
                if (button.getText().toLowerCase().contains("continue shopping")) {
                    return button;
                }
            }
            Thread.sleep(500);
        }
        return null;
    }

    private int getOrdersCount() throws InterruptedException {
        // wait until orders link is shown
        waitForElement(By.id("orders"), 15);

        // click on orders
        driver.findElement(By.id("orders")).click();

        // wait until orders are shown (stop after 8 seconds if there are no orders)
        waitForElement(By.cssSelector(".order"), 8);

        // get number of orders in orders page
        return driver.findElements(By.cssSelector(".order")).size();
    }

    private void login(String userName) throws InterruptedException {
        // wait until home page is loaded
        waitForElement(By.id("signin"), 15);

        // click on log out button if user is already logged in
        String signInText = driver.findElement(By.id("signin")).getText().toLowerCase().replace(" ", "");
        if (signInText.contains("logout")) {
            driver.findElement(By.id("signin")).click();
            waitOpenNewPage();
        }

        // click on sign in button
        driver.findElement(By.id("signin")).click();

        // wait until sign in form is shown
        waitForElement(By.id("username"), 15);

        // write username in username field
        driver.findElement(By.id("username")).click();
        driver.findElement(By.cssSelector("#username input")).sendKeys(userName, Keys.ENTER);

        // write testingisfun99 in password field
        driver.findElement(By.id("password")).click();
        driver.findElement(By.cssSelector("#password input")).sendKeys("testingisfun99", Keys.ENTER);

        // click on login
        driver.findElement(By.id("login-btn")).click();

        // wait until user is logged in (username shown in header)
        waitForElement(By.cssSelector(".username"), 15);
    }

    private void goToShippingForm() throws InterruptedException {
        // login with demouser
        login("demouser");

        // wait until products are shown
        waitForElement(By.cssSelector(".shelf-item__buy-btn"), 15);

        // add product (id = 1) in cart
        driver.findElement(By.cssSelector(".shelf-item__buy-btn")).click();

        // wait until checkout button is shown in cart
        waitForElement(By.cssSelector(".buy-btn"), 15);

        // click on checkout button in cart
        driver.findElement(By.cssSelector(".buy-btn")).click();

        // wait until shipping form is shown
        waitForElement(By.id("firstNameInput"), 15);
    }

    private void fillShippingFormAndSubmit(String firstName, String lastName, String address, String state, String postalCode) {
        // write first name (empty value = leave the field empty)
        if (!firstName.isEmpty()) driver.findElement(By.id("firstNameInput")).sendKeys(firstName);

        // write last name
        if (!lastName.isEmpty()) driver.findElement(By.id("lastNameInput")).sendKeys(lastName);

        // write address
        if (!address.isEmpty()) driver.findElement(By.id("addressLine1Input")).sendKeys(address);

        // write state
        if (!state.isEmpty()) driver.findElement(By.id("provinceInput")).sendKeys(state);

        // write postal code
        if (!postalCode.isEmpty()) driver.findElement(By.id("postCodeInput")).sendKeys(postalCode);

        // click on submit
        driver.findElement(By.id("checkout-shipping-continue")).click();
    }

    private void placeValidOrder() throws InterruptedException {
        goToShippingForm();
        fillShippingFormAndSubmit("Gana", "Emad", "12 Nasr City Street", "Cairo", "11765");

        // wait until confirmation message is shown
        waitForElement(By.id("confirmation-message"), 15);
    }

    @Test
    public void tcChk001_emptyCartCannotCheckout() throws InterruptedException {
        // login with demouser
        login("demouser");

        // check if cart is empty
        Assert.assertTrue(getCartQuantity() == 0, "Cart is not empty");

        // click on cart icon
        driver.findElement(By.cssSelector(".bag")).click();

        waitOpenNewPage();

        // click on checkout button if it is shown
        List<WebElement> checkoutButtons = driver.findElements(By.cssSelector(".buy-btn"));
        if (!checkoutButtons.isEmpty() && checkoutButtons.get(0).isDisplayed()) {
            checkoutButtons.get(0).click();
        }

        waitOpenNewPage();
        waitOpenNewPage();

        // check if user not moved to checkout page
        Assert.assertFalse(driver.getCurrentUrl().contains("checkout"), "User opened checkout with empty cart");
    }

    @Test
    public void tcChk002_checkoutOpensShippingForm() throws InterruptedException {
        goToShippingForm();

        // check if current page is checkout page
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout"), "Not checkout page");

        // check if all fields and submit button are shown
        Assert.assertTrue(driver.findElement(By.id("firstNameInput")).isDisplayed(), "First name field not shown");
        Assert.assertTrue(driver.findElement(By.id("lastNameInput")).isDisplayed(), "Last name field not shown");
        Assert.assertTrue(driver.findElement(By.id("addressLine1Input")).isDisplayed(), "Address field not shown");
        Assert.assertTrue(driver.findElement(By.id("provinceInput")).isDisplayed(), "State field not shown");
        Assert.assertTrue(driver.findElement(By.id("postCodeInput")).isDisplayed(), "Postal code field not shown");
        Assert.assertTrue(driver.findElement(By.id("checkout-shipping-continue")).isDisplayed(), "Submit button not shown");

        // check if all fields are empty
        Assert.assertEquals(driver.findElement(By.id("firstNameInput")).getAttribute("value"), "", "First name is not empty");
        Assert.assertEquals(driver.findElement(By.id("lastNameInput")).getAttribute("value"), "", "Last name is not empty");
        Assert.assertEquals(driver.findElement(By.id("addressLine1Input")).getAttribute("value"), "", "Address is not empty");
        Assert.assertEquals(driver.findElement(By.id("provinceInput")).getAttribute("value"), "", "State is not empty");
        Assert.assertEquals(driver.findElement(By.id("postCodeInput")).getAttribute("value"), "", "Postal code is not empty");
    }

    @Test
    public void tcChk003_submitWithAllFieldsEmpty() throws InterruptedException {
        goToShippingForm();

        // submit with all fields empty
        fillShippingFormAndSubmit("", "", "", "", "");

        waitOpenNewPage();
        waitOpenNewPage();

        // check if user still in checkout page and order not placed
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout"), "User left checkout page");
        Assert.assertFalse(isExistConfirmation(), "Order placed with empty fields");
    }

    @Test
    public void tcChk004_submitWithMissingPostalCode() throws InterruptedException {
        goToShippingForm();

        // submit without postal code
        fillShippingFormAndSubmit("Gana", "Emad", "12 Nasr City Street", "Cairo", "");

        waitOpenNewPage();
        waitOpenNewPage();

        // check if user still in checkout page and order not placed
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout"), "User left checkout page");
        Assert.assertFalse(isExistConfirmation(), "Order placed without postal code");
    }

    @Test
    public void tcChk005_submitValidDataShowsConfirmation() throws InterruptedException {
        placeValidOrder();

        // check if current page is confirmation page
        Assert.assertTrue(driver.getCurrentUrl().contains("confirmation"), "Not confirmation page");

        // check if confirmation message and continue shopping button are shown
        Assert.assertTrue(isExistConfirmation(), "Confirmation message not shown");
        Assert.assertTrue(getContinueShoppingButton() != null, "Continue shopping button not shown");
    }

    @Test
    public void tcChk006_verifySuccessMessage() throws InterruptedException {
        placeValidOrder();

        // get message
        String message = driver.findElement(By.id("confirmation-message")).getText();
        String successMessage = "Your Order has been successfully placed";

        // check if message shown and correct
        Assert.assertTrue(message.contains(successMessage), "Success message not correct");
    }

    @Test
    public void tcChk007_verifyCartClearedAfterOrder() throws InterruptedException {
        placeValidOrder();

        // click on continue shopping
        getContinueShoppingButton().click();

        // wait until catalog is shown
        waitForElement(By.cssSelector(".shelf-item"), 15);
        waitOpenNewPage();

        // check if cart quantity is cleared
        Assert.assertTrue(getCartQuantity() == 0, "Cart not cleared after order");
    }

    @Test
    public void tcChk008_continueShoppingRedirectsToCatalog() throws InterruptedException {
        placeValidOrder();

        // click on continue shopping
        getContinueShoppingButton().click();

        // wait until catalog is shown
        waitForElement(By.cssSelector(".shelf-item"), 15);
        waitOpenNewPage();

        // check if user left confirmation page
        Assert.assertFalse(driver.getCurrentUrl().contains("confirmation"), "Still in confirmation page");

        // check if all products are shown
        String message = driver.findElement(By.cssSelector(".products-found")).getText();
        Assert.assertTrue(message.contains("25 Product(s) found"), "Full catalog not shown");
        Assert.assertEquals(driver.findElements(By.cssSelector(".shelf-item")).size(), 25, "Products count not 25");

        // check if user still logged in
        Assert.assertTrue(driver.findElement(By.cssSelector(".username")).getText().contains("demouser"), "User not logged in");
    }

    @Test
    public void tcChk009_ordersPageWithExistingOrders() throws InterruptedException {
        // login with existing_orders_user
        login("existing_orders_user");

        // open orders page and get orders count
        int ordersCount = getOrdersCount();

        // check if current page is orders page
        Assert.assertTrue(driver.getCurrentUrl().contains("orders"), "Not orders page");

        // check if orders list not empty
        Assert.assertTrue(ordersCount > 0, "Orders page is empty");
    }

    @Test
    public void tcChk010_submitWithMissingFirstName() throws InterruptedException {
        goToShippingForm();

        // submit without first name
        fillShippingFormAndSubmit("", "Emad", "12 Nasr City Street", "Cairo", "11765");

        waitOpenNewPage();
        waitOpenNewPage();

        // check if user still in checkout page and order not placed
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout"), "User left checkout page");
        Assert.assertFalse(isExistConfirmation(), "Order placed without first name");
    }

    @Test
    public void tcChk011_submitWithMissingAddress() throws InterruptedException {
        goToShippingForm();

        // submit without address
        fillShippingFormAndSubmit("Gana", "Emad", "", "Cairo", "11765");

        waitOpenNewPage();
        waitOpenNewPage();

        // check if user still in checkout page and order not placed
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout"), "User left checkout page");
        Assert.assertFalse(isExistConfirmation(), "Order placed without address");
    }

    @Test
    public void tcChk012_submitWithMinimumOneCharacterValues() throws InterruptedException {
        goToShippingForm();

        // submit with one character in each field
        fillShippingFormAndSubmit("G", "E", "A", "C", "1");

        // wait until confirmation message is shown
        waitForElement(By.id("confirmation-message"), 15);

        // check if order placed
        Assert.assertTrue(isExistConfirmation(), "Order not placed with one character values");

        // get message
        String message = driver.findElement(By.id("confirmation-message")).getText();
        String successMessage = "Your Order has been successfully placed";

        // check if message correct
        Assert.assertTrue(message.contains(successMessage), "Success message not correct");
    }

    @Test
    public void tcChk013_orderHistoryUpdatedAfterNewOrder() throws InterruptedException {
        // login with demouser
        login("demouser");

        // get orders count before new order
        int ordersBefore = getOrdersCount();

        // open home page again and place new order
        driver.get(homePageURL);
        placeValidOrder();

        // click on continue shopping
        getContinueShoppingButton().click();

        // wait until catalog is shown
        waitForElement(By.cssSelector(".shelf-item"), 15);

        // get orders count after new order
        int ordersAfter = getOrdersCount();

        // check if orders increased by one
        Assert.assertTrue(ordersAfter == ordersBefore + 1, "Order history not updated");
    }

    @Test
    public void tcChk014_downloadOrderReceiptLink() throws InterruptedException {
        placeValidOrder();

        // wait until download receipt link is shown
        waitForElement(By.id("downloadpdf"), 15);

        // check if download receipt link is shown
        Assert.assertTrue(driver.findElement(By.id("downloadpdf")).isDisplayed(), "Download receipt link not shown");

        // click on download receipt link
        driver.findElement(By.id("downloadpdf")).click();

        waitOpenNewPage();

        // check if confirmation still shown
        Assert.assertTrue(isExistConfirmation(), "Confirmation disappeared after download");
    }
}