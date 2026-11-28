package retailflow.stepLib.actions;

import common.Customer;
import common.TestData;
import net.serenitybdd.core.steps.UIInteractionSteps;
import retailflow.pages.CartPage;
import retailflow.pages.CheckoutInformationPage;
import retailflow.pages.CheckoutOverviewPage;

public class CheckoutActions extends UIInteractionSteps {

    CartPage cartPage;
    CheckoutInformationPage checkoutInformationPage;
    CheckoutOverviewPage checkoutOverviewPage;

    public void goToCheckout() {
        cartPage.checkout();
    }

    public void submitCheckoutInformation() {
        submit(TestData.customer("default"));
    }

    public void submitCheckoutInformationWithout(String field) {
        submit(TestData.customer("default").without(field));
    }

    public void finishOrder() {
        checkoutOverviewPage.finish();
    }

    private void submit(Customer customer) {
        checkoutInformationPage.enterDetails(customer.firstName(), customer.lastName(), customer.postalCode());
        checkoutInformationPage.continueToOverview();
    }
}
