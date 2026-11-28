package retailflow.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;
import retailflow.stepLib.actions.CheckoutActions;
import retailflow.stepLib.checks.CheckoutChecks;

import java.util.List;

public class CheckoutSteps {

    @Steps
    CheckoutActions checkoutActions;

    @Steps
    CheckoutChecks checkoutChecks;

    @When("the shopper goes to checkout")
    public void theShopperGoesToCheckout() {
        checkoutActions.goToCheckout();
    }

    @When("the shopper submits their checkout information")
    public void theShopperSubmitsTheirCheckoutInformation() {
        checkoutActions.submitCheckoutInformation();
    }

    @When("the shopper submits the checkout information without the {string}")
    public void theShopperSubmitsTheCheckoutInformationWithout(String field) {
        checkoutActions.submitCheckoutInformationWithout(field);
    }

    @When("the shopper finishes the order")
    public void theShopperFinishesTheOrder() {
        checkoutActions.finishOrder();
    }

    @Then("the checkout information page is displayed")
    public void theCheckoutInformationPageIsDisplayed() {
        checkoutChecks.checkoutInformationPageIsDisplayed();
    }

    @Then("the checkout error {string} is displayed")
    public void theCheckoutErrorIsDisplayed(String messageKey) {
        checkoutChecks.checkoutErrorIsDisplayed(messageKey);
    }

    @Then("the checkout overview page is displayed")
    public void theCheckoutOverviewPageIsDisplayed() {
        checkoutChecks.checkoutOverviewIsDisplayed();
    }

    @Then("the checkout overview lists only these products")
    public void theCheckoutOverviewListsOnlyTheseProducts(List<String> productNames) {
        checkoutChecks.overviewContainsOnly(productNames);
    }

    @Then("the order confirmation is displayed")
    public void theOrderConfirmationIsDisplayed() {
        checkoutChecks.orderConfirmationIsDisplayed();
    }
}
