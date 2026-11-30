package Checkout;

import Pages.CheckoutPage;
import Pages.ConfirmationPage;
import Pages.HomePage;
import Pages.LoginPage;
import Pages.OrdersPage;
import base.DriverManager;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class Checkout extends DriverManager {

    private void waitOpenNewPage() throws InterruptedException {
        Thread.sleep(1000);
    }

    private HomePage login(String userName) throws InterruptedException {
        HomePage homePage = new HomePage(driver);

        // wait until home page is loaded
        homePage.waitForSigninButton();

        // click on log out button if user is already logged in
        if (homePage.getSigninButtonText().toLowerCase().replace(" ", "").contains("logout")) {
            homePage.clickOnSigninButton();
            waitOpenNewPage();
        }

        // click on sign in button
        LoginPage loginPage = homePage.clickOnSigninButton();

        // wait until sign in form is shown
        loginPage.waitForLoginForm();

        // write username and password then click on login
        loginPage.setUserNameInput(userName);
        loginPage.setPasswordInput("testingisfun99");
        loginPage.clickOnLoginButton();

        // wait until user is logged in (username shown in header)
        homePage.waitForUserName();

        return homePage;
    }

    private CheckoutPage goToShippingForm() throws InterruptedException {
        // login with demouser
        HomePage homePage = login("demouser");

        // wait until products are shown
        homePage.waitForProducts();

        // add product (id = 1) in cart
        homePage.addToCartByNumberOfProducts(1);

        // wait until checkout button is shown in cart then click on it
        homePage.waitForCheckoutButton();
        CheckoutPage checkoutPage = homePage.clickOnCheckoutButton();

        // wait until shipping form is shown
        checkoutPage.waitForForm();

        return checkoutPage;
    }

    private ConfirmationPage placeValidOrder() throws InterruptedException {
        CheckoutPage checkoutPage = goToShippingForm();

        // fill valid data then submit
        checkoutPage.fillShippingForm("Gana", "Emad", "12 Nasr City Street", "Cairo", "11765");
        ConfirmationPage confirmationPage = checkoutPage.clickOnSubmitButton();

        // wait until confirmation message is shown
        confirmationPage.waitForConfirmation();

        return confirmationPage;
    }

    private int getOrdersCount(HomePage homePage) throws InterruptedException {
        // click on orders
        homePage.clickOnOrdersButton();

        // wait until orders are shown
        OrdersPage ordersPage = new OrdersPage(driver);
        ordersPage.waitForOrders();

        // get number of orders in orders page
        return ordersPage.getOrdersCount();
    }

    @Test
    public void tcChk001_emptyCartCannotCheckout() throws InterruptedException {
        // login with demouser
        HomePage homePage = login("demouser");

        // check if cart is empty
        Assert.assertTrue(homePage.getCartQuantity() == 0, "Cart is not empty");

        // open the cart
        homePage.clickOnCartFlyoutButton();

        waitOpenNewPage();

        // click on checkout button if it is shown
        if (homePage.isCheckoutButtonDisplayed()) {
            homePage.clickOnCheckoutButton();
        }

        waitOpenNewPage();
        waitOpenNewPage();

        // check if user not moved to checkout page
        Assert.assertFalse(driver.getCurrentUrl().contains("checkout"), "User opened checkout with empty cart");
    }

    @Test
    public void tcChk002_checkoutOpensShippingForm() throws InterruptedException {
        CheckoutPage checkoutPage = goToShippingForm();

        // check if current page is checkout page
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout"), "Not checkout page");

        // check if the 5 fields are shown and empty
        List<WebElement> fields = checkoutPage.getFields();
        Assert.assertEquals(fields.size(), 5, "Shipping fields are not 5");
        for (WebElement field : fields) {
            Assert.assertTrue(field.isDisplayed(), "A field is not shown");
            Assert.assertEquals(field.getAttribute("value"), "", "A field is not empty");
        }

        // check if submit button is shown
        Assert.assertTrue(checkoutPage.isSubmitButtonDisplayed(), "Submit button not shown");
    }

    @Test
    public void tcChk003_submitWithAllFieldsEmpty() throws InterruptedException {
        CheckoutPage checkoutPage = goToShippingForm();

        // submit with all fields empty
        checkoutPage.fillShippingForm("", "", "", "", "");
        ConfirmationPage confirmationPage = checkoutPage.clickOnSubmitButton();

        waitOpenNewPage();
        waitOpenNewPage();

        // check if user still in checkout page and order not placed
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout"), "User left checkout page");
        Assert.assertFalse(confirmationPage.isConfirmationMessageExist(), "Order placed with empty fields");
    }

    @Test
    public void tcChk004_submitWithMissingPostalCode() throws InterruptedException {
        CheckoutPage checkoutPage = goToShippingForm();

        // submit without postal code
        checkoutPage.fillShippingForm("Gana", "Emad", "12 Nasr City Street", "Cairo", "");
        ConfirmationPage confirmationPage = checkoutPage.clickOnSubmitButton();

        waitOpenNewPage();
        waitOpenNewPage();

        // check if user still in checkout page and order not placed
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout"), "User left checkout page");
        Assert.assertFalse(confirmationPage.isConfirmationMessageExist(), "Order placed without postal code");
    }

    @Test
    public void tcChk005_submitValidDataShowsConfirmation() throws InterruptedException {
        ConfirmationPage confirmationPage = placeValidOrder();

        // check if current page is confirmation page
        Assert.assertTrue(driver.getCurrentUrl().contains("confirmation"), "Not confirmation page");

        // check if confirmation message and continue shopping button are shown
        Assert.assertTrue(confirmationPage.isConfirmationMessageExist(), "Confirmation message not shown");
        Assert.assertTrue(confirmationPage.isContinueShoppingButtonExist(), "Continue shopping button not shown");
    }

    @Test
    public void tcChk006_verifySuccessMessage() throws InterruptedException {
        ConfirmationPage confirmationPage = placeValidOrder();

        // get message
        String message = confirmationPage.getConfirmationMessage();
        String successMessage = "Your Order has been successfully placed";

        // check if message shown and correct
        Assert.assertTrue(message.contains(successMessage), "Success message not correct");
    }

    @Test
    public void tcChk007_verifyCartClearedAfterOrder() throws InterruptedException {
        ConfirmationPage confirmationPage = placeValidOrder();

        // click on continue shopping
        HomePage homePage = confirmationPage.clickOnContinueShoppingButton();

        // wait until catalog is shown
        homePage.waitForProducts();
        waitOpenNewPage();

        // check if cart quantity is cleared
        Assert.assertTrue(homePage.getCartQuantity() == 0, "Cart not cleared after order");
    }

    @Test
    public void tcChk008_continueShoppingRedirectsToCatalog() throws InterruptedException {
        ConfirmationPage confirmationPage = placeValidOrder();

        // click on continue shopping
        HomePage homePage = confirmationPage.clickOnContinueShoppingButton();

        // wait until catalog is shown
        homePage.waitForProducts();
        waitOpenNewPage();

        // check if user left confirmation page
        Assert.assertFalse(driver.getCurrentUrl().contains("confirmation"), "Still in confirmation page");

        // check if all products are shown
        Assert.assertTrue(homePage.getProductsFoundText().contains("25 Product(s) found"), "Full catalog not shown");
        Assert.assertEquals(homePage.getProductsCount(), 25, "Products count not 25");

        // check if user still logged in
        Assert.assertTrue(homePage.getUserName().contains("demouser"), "User not logged in");
    }

    @Test
    public void tcChk009_ordersPageWithExistingOrders() throws InterruptedException {
        // login with existing_orders_user
        HomePage homePage = login("existing_orders_user");

        // open orders page and get orders count
        int ordersCount = getOrdersCount(homePage);

        // check if current page is orders page
        Assert.assertTrue(driver.getCurrentUrl().contains("orders"), "Not orders page");

        // check if orders list not empty
        Assert.assertTrue(ordersCount > 0, "Orders page is empty");
    }

    @Test
    public void tcChk010_submitWithMissingFirstName() throws InterruptedException {
        CheckoutPage checkoutPage = goToShippingForm();

        // submit without first name
        checkoutPage.fillShippingForm("", "Emad", "12 Nasr City Street", "Cairo", "11765");
        ConfirmationPage confirmationPage = checkoutPage.clickOnSubmitButton();

        waitOpenNewPage();
        waitOpenNewPage();

        // check if user still in checkout page and order not placed
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout"), "User left checkout page");
        Assert.assertFalse(confirmationPage.isConfirmationMessageExist(), "Order placed without first name");
    }

    @Test
    public void tcChk011_submitWithMissingAddress() throws InterruptedException {
        CheckoutPage checkoutPage = goToShippingForm();

        // submit without address
        checkoutPage.fillShippingForm("Gana", "Emad", "", "Cairo", "11765");
        ConfirmationPage confirmationPage = checkoutPage.clickOnSubmitButton();

        waitOpenNewPage();
        waitOpenNewPage();

        // check if user still in checkout page and order not placed
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout"), "User left checkout page");
        Assert.assertFalse(confirmationPage.isConfirmationMessageExist(), "Order placed without address");
    }

    @Test
    public void tcChk012_submitWithMinimumOneCharacterValues() throws InterruptedException {
        CheckoutPage checkoutPage = goToShippingForm();

        // submit with one character in each field
        checkoutPage.fillShippingForm("G", "E", "A", "C", "1");
        ConfirmationPage confirmationPage = checkoutPage.clickOnSubmitButton();

        // wait until confirmation message is shown
        confirmationPage.waitForConfirmation();

        // check if order placed
        Assert.assertTrue(confirmationPage.isConfirmationMessageExist(), "Order not placed with one character values");

        // get message
        String message = confirmationPage.getConfirmationMessage();
        String successMessage = "Your Order has been successfully placed";

        // check if message correct
        Assert.assertTrue(message.contains(successMessage), "Success message not correct");
    }

    @Test
    public void tcChk013_orderHistoryUpdatedAfterNewOrder() throws InterruptedException {
        // login with demouser
        HomePage homePage = login("demouser");

        // get orders count before new order
        int ordersBefore = getOrdersCount(homePage);

        // open home page again and place new order
        driver.get(homePageURL);
        ConfirmationPage confirmationPage = placeValidOrder();

        // click on continue shopping and wait until catalog is shown
        homePage = confirmationPage.clickOnContinueShoppingButton();
        homePage.waitForProducts();

        // get orders count after new order
        int ordersAfter = getOrdersCount(homePage);

        // check if orders increased by one
        Assert.assertTrue(ordersAfter == ordersBefore + 1, "Order history not updated");
    }

    @Test
    public void tcChk014_downloadOrderReceiptLink() throws InterruptedException {
        ConfirmationPage confirmationPage = placeValidOrder();

        // wait until download receipt link is shown
        confirmationPage.waitForDownloadReceiptLink();

        // check if download receipt link is shown
        Assert.assertTrue(confirmationPage.isDownloadReceiptLinkDisplayed(), "Download receipt link not shown");

        // click on download receipt link
        confirmationPage.clickOnDownloadReceiptLink();

        waitOpenNewPage();

        // check if confirmation still shown
        Assert.assertTrue(confirmationPage.isConfirmationMessageExist(), "Confirmation disappeared after download");
    }
}