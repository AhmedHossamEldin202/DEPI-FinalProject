package Product_Catalog.stepdefinitions;

import Product_Catalog.base.DriverManager;
import Product_Catalog.pages.CatalogPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.Arrays;

public class CatalogSteps {

    private CatalogPage catalog() {
        return new CatalogPage(DriverManager.getDriver());
    }

    @Given("I am on the catalog page")
    public void iAmOnTheCatalogPage() {
        catalog().open();
    }

    @When("I select vendor {string}")
    public void iSelectVendor(String vendor) {
        catalog().clickVendor(vendor);
    }

    @When("I deselect vendor {string}")
    public void iDeselectVendor(String vendor) {
        catalog().clickVendor(vendor);
    }

    @When("I sort by {string}")
    public void iSortBy(String option) {
        catalog().sortBy(option);
    }

    @Then("the banner should show {int} products found")
    public void bannerShouldShow(int expected) {
        catalog().waitForBannerCount(expected);
        Assert.assertEquals(catalog().getBannerCount(), expected);
    }

    @Then("{int} product cards should be displayed")
    public void cardsShouldBeDisplayed(int expected) {
        Assert.assertEquals(catalog().getCardsCount(), expected);
    }


    @Then("the banner count should equal the visible cards count")
    public void bannerEqualsCards() {

        CatalogPage c = catalog();

        WebDriverWait wait = new WebDriverWait(
                DriverManager.getDriver(),
                Duration.ofSeconds(15)
        );

        wait.until(d ->
                c.getBannerCount() == c.getCardsCount()
        );

        Assert.assertEquals(
                c.getBannerCount(),
                c.getCardsCount(),
                "Banner count does not match visible product cards"
        );
    }


    @Then("all displayed products should belong to {string}")
    public void allBelongTo(String vendors) {
        Assert.assertTrue(catalog().allProductsBelongTo(Arrays.asList(vendors.split(","))),
                "Some products do not belong to: " + vendors);
    }

    @Then("products should be sorted by price ascending")
    public void sortedAsc() {
        Assert.assertTrue(catalog().isSortedAscending(), "Prices are not ascending");
    }

    @Then("products should be sorted by price descending")
    public void sortedDesc() {
        Assert.assertTrue(catalog().isSortedDescending(), "Prices are not descending");
    }

    @Then("the sort dropdown should show {string}")
    public void sortDropdownShows(String expected) {
        Assert.assertEquals(catalog().getSelectedSort(), expected);
    }

    @Then("every product card should show complete details")
    public void cardsComplete() {
        Assert.assertTrue(catalog().allCardsHaveCompleteDetails(), "Some cards have missing details");
    }

    @Then("there should be no duplicate products")
    public void noDuplicates() {
        Assert.assertTrue(catalog().hasNoDuplicates(), "Duplicate products found");
    }
}