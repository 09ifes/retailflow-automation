package retailflow.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;
import retailflow.stepLib.actions.CartActions;
import retailflow.stepLib.checks.CartChecks;

import java.util.List;

public class CartSteps {

    @Steps
    CartActions cartActions;

    @Steps
    CartChecks cartChecks;

    @When("the shopper opens the cart")
    public void theShopperOpensTheCart() {
        cartActions.openCart();
    }

    @When("the shopper continues shopping")
    public void theShopperContinuesShopping() {
        cartActions.continueShopping();
    }

    @When("the shopper removes {string} from the cart")
    public void theShopperRemovesFromTheCart(String productName) {
        cartActions.removeFromCart(productName);
    }

    @Then("the cart page is displayed")
    public void theCartPageIsDisplayed() {
        cartChecks.cartPageIsDisplayed();
    }

    @Then("the cart badge shows {int}")
    public void theCartBadgeShows(int expectedCount) {
        cartChecks.cartBadgeShows(expectedCount);
    }

    @Then("the cart badge is not displayed")
    public void theCartBadgeIsNotDisplayed() {
        cartChecks.cartBadgeIsNotDisplayed();
    }

    @Then("the cart contains only these products")
    public void theCartContainsOnlyTheseProducts(List<String> productNames) {
        cartChecks.cartContainsOnly(productNames);
    }
}
