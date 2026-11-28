package retailflow.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;
import retailflow.stepLib.actions.ProductActions;
import retailflow.stepLib.checks.ProductChecks;

public class CatalogueSteps {

    @Steps
    ProductActions productActions;

    @Steps
    ProductChecks productChecks;

    @When("the shopper sorts the products by {string}")
    public void theShopperSortsTheProductsBy(String sortOption) {
        productActions.sortProductsBy(sortOption);
    }

    @When("the shopper adds {string} to the cart")
    public void theShopperAddsToTheCart(String productName) {
        productActions.addToCart(productName);
    }

    @When("the shopper removes {string} from the product list")
    public void theShopperRemovesFromTheProductList(String productName) {
        productActions.removeFromProductList(productName);
    }

    @Then("the products are listed in {string} order")
    public void theProductsAreListedInOrder(String sortOption) {
        productChecks.productsAreListedInOrder(sortOption);
    }
}
