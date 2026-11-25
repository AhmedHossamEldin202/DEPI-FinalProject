package Product_Catalog.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features/catalog",
        glue = {"Product_Catalog.stepdefinitions", "Product_Catalog.hooks"},
        plugin = {"pretty", "html:target/catalog-report.html"},
        tags = "@test"
)
public class CatalogRunner extends AbstractTestNGCucumberTests {
}

