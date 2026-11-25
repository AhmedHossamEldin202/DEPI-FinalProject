package Product_Catalog.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class CatalogPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // ===== Locators =====
    private final By productCards  = By.cssSelector(".shelf-item");
    private final By productNames  = By.cssSelector(".shelf-item__title");
    private final By productPrices = By.cssSelector(".shelf-item__price .val b");
    private final By productImages = By.cssSelector(".shelf-item__thumb img");
    private final By addToCartBtns = By.cssSelector(".shelf-item__buy-btn");
    private final By banner        = By.cssSelector(".products-found ");
    private final By sortDropdown  = By.cssSelector(".sort select");

    public CatalogPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ===== Actions =====

    public void open() {

        try {
            driver.get("https://bstackdemo.com/");
        } catch (org.openqa.selenium.TimeoutException e) {
            System.out.println("Page load took too long. Waiting for products...");
        }

        wait.until(d -> !d.findElements(productCards).isEmpty());
    }


    private By vendorCheckbox(String vendor) {
        return By.xpath("//span[@class='checkmark' and normalize-space()='" + vendor + "']");
    }


    public void clickVendor(String vendor) {

        int oldCount = getCardsCount();

        wait.until(ExpectedConditions.elementToBeClickable(vendorCheckbox(vendor)))
                .click();

        wait.until(d -> getCardsCount() != oldCount);
    }




    public void sortBy(String visibleText) {

        Select sort = new Select(driver.findElement(sortDropdown));

        sort.selectByVisibleText(visibleText);

        wait.until(d -> {
            try {
                List<Double> prices = getPrices();

                if (prices.isEmpty()) {
                    return false;
                }

                for (int i = 1; i < prices.size(); i++) {

                    if (visibleText.equals("Lowest to highest")
                            && prices.get(i) < prices.get(i - 1)) {
                        return false;
                    }

                    if (visibleText.equals("Highest to lowest")
                            && prices.get(i) > prices.get(i - 1)) {
                        return false;
                    }
                }

                return true;

            } catch (org.openqa.selenium.StaleElementReferenceException e) {
                return false;
            }
        });
    }



    public String getSelectedSort() {
        return new Select(driver.findElement(sortDropdown)).getFirstSelectedOption().getText();
    }

    // ===== Getters =====
    public int getCardsCount() {
        return driver.findElements(productCards).size();
    }

    public int getBannerCount() {
        String text = driver.findElement(banner).getText();   // "25 Product(s) found."
        return Integer.parseInt(text.replaceAll("[^0-9]", ""));
    }

    public void waitForBannerCount(int expected) {
        wait.until(d -> getBannerCount() == expected);
    }

    public List<String> getNames() {
        return driver.findElements(productNames).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public List<Double> getPrices() {
        return driver.findElements(productPrices).stream()
                .map(e -> Double.parseDouble(e.getText().replaceAll("[^0-9.]", "")))
                .collect(Collectors.toList());
    }

    // ===== Validations =====

    public boolean isSortedAscending() {

        List<Double> p = getPrices();

        System.out.println("======= ASCENDING PRICE CHECK =======");

        for (Double price : p) {
            System.out.println("Price: " + price);
        }

        for (int i = 1; i < p.size(); i++) {

            if (p.get(i) < p.get(i - 1)) {
                System.out.println("Sorting Error!");
                System.out.println("Previous price: " + p.get(i - 1));
                System.out.println("Current price: " + p.get(i));
                return false;
            }
        }

        System.out.println("Prices are sorted correctly!");
        return true;
    }


    public boolean isSortedDescending() {
        List<Double> p = getPrices();
        for (int i = 1; i < p.size(); i++) {
            if (p.get(i) > p.get(i - 1)) return false;
        }
        return true;
    }

    public static String keywordFor(String vendor) {
        switch (vendor) {
            case "Apple":   return "iPhone";
            case "Samsung": return "Galaxy";
            case "Google":  return "Pixel";
            case "OnePlus": return "One Plus";
            default: throw new IllegalArgumentException("Unknown vendor: " + vendor);
        }
    }


    public boolean allProductsBelongTo(List<String> vendors) {

        List<String> keywords = vendors.stream()
                .map(CatalogPage::keywordFor)
                .collect(Collectors.toList());

        List<String> names = getNames();

        System.out.println("========== VENDOR VALIDATION ==========");
        System.out.println("Expected vendors: " + vendors);

        for (String name : names) {
            System.out.println("Product name: [" + name + "]");
        }

        boolean result = names.stream()
                .allMatch(name -> keywords.stream()
                        .anyMatch(keyword ->
                                name.toLowerCase().contains(
                                        keyword.toLowerCase()
                                )
                        ));

        System.out.println("Validation result: " + result);
        System.out.println("=======================================");

        return result;
    }


    public boolean allCardsHaveCompleteDetails() {
        int n = getCardsCount();
        return getNames().stream().noneMatch(String::isBlank)
                && getPrices().size() == n
                && driver.findElements(productImages).size() == n
                && driver.findElements(addToCartBtns).size() == n
                && driver.findElements(addToCartBtns).stream().allMatch(WebElement::isEnabled);
    }

    public boolean hasNoDuplicates() {
        List<String> names = getNames();
        return names.size() == new HashSet<>(names).size();
    }
}