package Product_Catalog;

import base.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

public class ProductCatalog extends DriverManager {

    private void waitOpenNewPage() throws InterruptedException {
        Thread.sleep(1000);
    }

    private void waitForCards() throws InterruptedException {
        // check every half second until products are shown (stop after 15 seconds)
        for (int i = 0; i < 30; ++i) {
            if (!driver.findElements(By.cssSelector(".shelf-item")).isEmpty()) {
                return;
            }
            Thread.sleep(500);
        }
    }

    private int getCardsCount() {
        return driver.findElements(By.cssSelector(".shelf-item")).size();
    }

    private int getBannerCount() {
        // get banner (25 Product(s) found.)
        List<WebElement> banner = driver.findElements(By.cssSelector(".products-found"));
        if (banner.isEmpty()) {
            return -1;
        }

        // get the number from banner text
        String digits = banner.get(0).getText().replaceAll("[^0-9]", "");
        return digits.isEmpty() ? -1 : Integer.parseInt(digits);
    }

    private void waitForCount(int expected) throws InterruptedException {
        // check every half second until banner and cards show the expected number (stop after 10 seconds)
        for (int i = 0; i < 20; ++i) {
            if (getBannerCount() == expected && getCardsCount() == expected) {
                return;
            }
            Thread.sleep(500);
        }
        Assert.fail("Expected " + expected + " products but banner shows " + getBannerCount() + " and cards are " + getCardsCount());
    }

    private void clickVendor(String vendor) {
        // get all vendors checkboxes
        List<WebElement> vendors = driver.findElements(By.cssSelector(".checkmark"));

        // search for the vendor and click on it (click again to deselect)
        for (WebElement v : vendors) {
            if (v.getText().trim().equalsIgnoreCase(vendor)) {
                v.click();
                return;
            }
        }
        Assert.fail("Vendor not found: " + vendor);
    }

    private void sortBy(String optionText) {
        // get all options in order by dropdown
        List<WebElement> options = driver.findElements(By.cssSelector(".sort select option"));

        // search for the option and click on it
        for (WebElement option : options) {
            if (option.getText().trim().equalsIgnoreCase(optionText)) {
                option.click();
                return;
            }
        }
        Assert.fail("Sort option not found: " + optionText);
    }

    private String getSelectedSort() {
        // get all options in order by dropdown
        List<WebElement> options = driver.findElements(By.cssSelector(".sort select option"));

        // return the text of the selected option
        for (WebElement option : options) {
            if (option.isSelected()) {
                return option.getText().trim();
            }
        }
        return "";
    }

    private List<String> getNames() {
        List<WebElement> names = driver.findElements(By.cssSelector(".shelf-item__title"));
        List<String> productNames = new ArrayList<>();

        for (WebElement name : names) {
            productNames.add(name.getText().trim());
        }
        return productNames;
    }

    private List<Double> getPrices() {
        List<WebElement> prices = driver.findElements(By.cssSelector(".shelf-item__price .val b"));
        List<Double> productPrices = new ArrayList<>();

        for (WebElement price : prices) {
            productPrices.add(Double.parseDouble(price.getText().replaceAll("[^0-9.]", "")));
        }
        return productPrices;
    }

    private boolean isSorted(boolean ascending) {
        List<Double> prices = getPrices();

        // check if each price is bigger (or smaller) than the price before it
        for (int i = 1; i < prices.size(); ++i) {
            if (ascending && prices.get(i) < prices.get(i - 1)) return false;
            if (!ascending && prices.get(i) > prices.get(i - 1)) return false;
        }
        return true;
    }

    private void waitForSorted(boolean ascending) throws InterruptedException {
        // check every half second until prices are sorted (stop after 10 seconds)
        for (int i = 0; i < 20; ++i) {
            if (isSorted(ascending)) {
                return;
            }
            Thread.sleep(500);
        }
        Assert.fail("Prices are not sorted " + (ascending ? "ascending" : "descending") + ": " + getPrices());
    }

    private String simplify(String text) {
        // remove spaces and make letters small (One Plus 8 and OnePlus 8 become the same)
        return text.replace(" ", "").toLowerCase();
    }

    private String getKeyword(String vendor) {
        // word that must be in the name of every product of this vendor
        if (vendor.equals("Apple")) return "iphone";
        if (vendor.equals("Samsung")) return "galaxy";
        if (vendor.equals("Google")) return "pixel";
        return "oneplus";
    }

    private boolean isAllProductsBelongTo(String... vendors) {
        // check if every product belongs to one of the given vendors
        for (String name : getNames()) {
            boolean belongs = false;
            for (String vendor : vendors) {
                if (simplify(name).contains(getKeyword(vendor))) {
                    belongs = true;
                }
            }
            if (!belongs) {
                return false;
            }
        }
        return true;
    }

    private int countProductsOf(String vendor) {
        // count products that belong to the vendor
        int count = 0;
        for (String name : getNames()) {
            if (simplify(name).contains(getKeyword(vendor))) {
                ++count;
            }
        }
        return count;
    }

    private boolean isExistDuplicates() {
        // check if any name is repeated
        List<String> names = getNames();
        for (int i = 0; i < names.size(); ++i) {
            for (int j = i + 1; j < names.size(); ++j) {
                if (names.get(i).equals(names.get(j))) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean isCardsComplete() {
        int cards = getCardsCount();

        // check if all names are not blank
        for (String name : getNames()) {
            if (name.isEmpty()) return false;
        }

        // check if each card has price
        if (getPrices().size() != cards) return false;

        // check if each card has image and image src is not blank
        List<WebElement> images = driver.findElements(By.cssSelector(".shelf-item__thumb img"));
        if (images.size() != cards) return false;
        for (WebElement img : images) {
            String srcLink = img.getAttribute("src");
            if (srcLink == null || srcLink.trim().isEmpty()) return false;
        }

        // check if each card has add to cart button
        List<WebElement> buttons = driver.findElements(By.cssSelector(".shelf-item__buy-btn"));
        if (buttons.size() != cards) return false;
        for (WebElement button : buttons) {
            if (!button.isDisplayed()) return false;
        }
        return true;
    }

    @Test
    public void tcCat001_defaultCatalogShows25Devices() throws InterruptedException {
        waitForCards();

        // check if banner and cards are 25
        waitForCount(25);
        Assert.assertTrue(driver.findElement(By.cssSelector(".products-found")).getText().contains("25 Product(s) found"), "Banner text not correct");

        // check number of products for each vendor
        Assert.assertEquals(countProductsOf("Apple"), 9, "Apple products not 9");
        Assert.assertEquals(countProductsOf("Samsung"), 7, "Samsung products not 7");
        Assert.assertEquals(countProductsOf("Google"), 3, "Google products not 3");
        Assert.assertEquals(countProductsOf("OnePlus"), 6, "OnePlus products not 6");

        // check if all cards have complete details
        Assert.assertTrue(isCardsComplete(), "Some cards have missing details");
    }

    @Test
    public void tcCat002_appleFilterShows9Devices() throws InterruptedException {
        waitForCards();

        // click on Apple vendor
        clickVendor("Apple");

        // check if banner and cards are 9 and all products are Apple
        waitForCount(9);
        Assert.assertTrue(isAllProductsBelongTo("Apple"), "Some products are not Apple");
    }

    @Test
    public void tcCat003_samsungFilterShows7Devices() throws InterruptedException {
        waitForCards();

        // click on Samsung vendor
        clickVendor("Samsung");

        // check if banner and cards are 7 and all products are Samsung
        waitForCount(7);
        Assert.assertTrue(isAllProductsBelongTo("Samsung"), "Some products are not Samsung");
    }

    @Test
    public void tcCat004_appleAndGoogleFilterShows12Devices() throws InterruptedException {
        waitForCards();

        // click on Apple and Google vendors
        clickVendor("Apple");
        clickVendor("Google");

        // check if banner and cards are 12 (9 + 3) and all products are Apple or Google
        waitForCount(12);
        Assert.assertTrue(isAllProductsBelongTo("Apple", "Google"), "Some products are not Apple or Google");

        // click on Apple again to deselect it
        clickVendor("Apple");

        // check if only 3 Google products are left
        waitForCount(3);
        Assert.assertTrue(isAllProductsBelongTo("Google"), "Some products are not Google");
    }

    @Test
    public void tcCat005_deselectFilterRestoresCatalog() throws InterruptedException {
        waitForCards();

        // click on Apple vendor then check count
        clickVendor("Apple");
        waitForCount(9);

        // click on Apple again to deselect it
        clickVendor("Apple");

        // check if all 25 products are back without reloading the page
        waitForCount(25);
    }

    @Test
    public void tcCat006_bannerMatchesVisibleCards() throws InterruptedException {
        waitForCards();

        String[] vendors = {"Apple", "Samsung", "Google", "OnePlus"};
        int[] expected = {9, 7, 3, 6};
        int sum = 0;

        for (int i = 0; i < vendors.length; ++i) {
            // click on vendor and check banner and cards
            clickVendor(vendors[i]);
            waitForCount(expected[i]);
            Assert.assertEquals(getBannerCount(), getCardsCount(), "Banner and cards are different for " + vendors[i]);
            sum += getBannerCount();

            // click on vendor again to deselect it
            clickVendor(vendors[i]);
            waitForCount(25);
        }

        // check if sum of all vendors is 25
        Assert.assertEquals(sum, 25, "Sum of vendors is not 25");
    }

    @Test
    public void tcCat007_sortLowestToHighest() throws InterruptedException {
        waitForCards();

        // sort from lowest to highest
        sortBy("Lowest to highest");

        // check if prices are ascending and banner still 25
        waitForSorted(true);
        waitForCount(25);
    }

    @Test
    public void tcCat008_sortHighestToLowest() throws InterruptedException {
        waitForCards();

        // sort from highest to lowest
        sortBy("Highest to lowest");

        // check if prices are descending and banner still 25
        waitForSorted(false);
        waitForCount(25);
    }

    @Test
    public void tcCat009_vendorFilterWithSorting() throws InterruptedException {
        waitForCards();

        // click on Samsung vendor then sort from lowest to highest
        clickVendor("Samsung");
        waitForCount(7);
        sortBy("Lowest to highest");
        waitForSorted(true);

        // click on Samsung again to deselect it
        clickVendor("Samsung");

        // check if all 25 products are back and sort still active
        waitForCount(25);
        waitForSorted(true);
    }

    @Test
    public void tcCat010_onePlusFilterShows6Devices() throws InterruptedException {
        waitForCards();

        // click on OnePlus vendor
        clickVendor("OnePlus");

        // check if banner and cards are 6 and all products are OnePlus
        waitForCount(6);
        Assert.assertTrue(isAllProductsBelongTo("OnePlus"), "Some products are not OnePlus");
    }

    @Test
    public void tcCat011_googleFilterShows3Devices() throws InterruptedException {
        waitForCards();

        // click on Google vendor
        clickVendor("Google");

        // check if banner and cards are 3 and all products are Google
        waitForCount(3);
        Assert.assertTrue(isAllProductsBelongTo("Google"), "Some products are not Google");
    }

    @Test
    public void tcCat012_allVendorsShowFullCatalog() throws InterruptedException {
        waitForCards();

        // click on the four vendors
        clickVendor("Apple");
        clickVendor("Samsung");
        clickVendor("Google");
        clickVendor("OnePlus");

        // check if banner and cards are 25 and no product is repeated
        waitForCount(25);
        Assert.assertFalse(isExistDuplicates(), "Duplicate products found");
    }

    @Test
    public void tcCat013_sortOrderPreservedWhenChangingFilters() throws InterruptedException {
        waitForCards();

        // sort first then click on Apple and Google vendors
        sortBy("Lowest to highest");
        clickVendor("Apple");
        clickVendor("Google");
        waitForCount(12);

        // check if dropdown still shows the same option and prices still ascending
        Assert.assertEquals(getSelectedSort(), "Lowest to highest", "Sort option changed");
        waitForSorted(true);

        // click on Apple again to deselect it
        clickVendor("Apple");
        waitForCount(3);

        // check if sort still the same
        Assert.assertEquals(getSelectedSort(), "Lowest to highest", "Sort option changed after deselect");
        waitForSorted(true);
    }

    @Test
    public void tcCat014_cardDetailsCorrectAfterFilterAndSort() throws InterruptedException {
        waitForCards();

        // click on Samsung vendor then sort from lowest to highest
        clickVendor("Samsung");
        waitForCount(7);
        sortBy("Lowest to highest");
        waitForSorted(true);

        // check if all cards still have complete details and all products are Samsung
        Assert.assertTrue(isCardsComplete(), "Some cards have missing details");
        Assert.assertTrue(isAllProductsBelongTo("Samsung"), "Some products are not Samsung");
    }
}