package retailflow.stepLib.checks;

import common.TestData;
import net.serenitybdd.core.steps.UIInteractionSteps;
import retailflow.pages.CheckoutCompletePage;
import retailflow.pages.CheckoutInformationPage;
import retailflow.pages.CheckoutOverviewPage;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class CheckoutChecks extends UIInteractionSteps {

    CheckoutInformationPage checkoutInformationPage;
    CheckoutOverviewPage checkoutOverviewPage;
    CheckoutCompletePage checkoutCompletePage;

    public void checkoutInformationPageIsDisplayed() {
        assertThat(checkoutInformationPage.isDisplayed())
                .as("checkout information page is displayed")
                .isTrue();
        assertThat(checkoutInformationPage.title())
                .as("checkout information page title")
                .isEqualTo("Checkout: Your Information");
    }

    public void checkoutErrorIsDisplayed(String messageKey) {
        assertThat(checkoutInformationPage.errorMessageText())
                .as("checkout error message")
                .isEqualTo(TestData.message(messageKey));
    }

    public void checkoutOverviewIsDisplayed() {
        assertThat(checkoutOverviewPage.isDisplayed())
                .as("checkout overview page is displayed")
                .isTrue();
        assertThat(checkoutOverviewPage.title())
                .as("checkout overview page title")
                .isEqualTo("Checkout: Overview");
    }

    public void overviewContainsOnly(List<String> expectedProducts) {
        assertThat(checkoutOverviewPage.itemNames())
                .as("products in the order overview")
                .containsExactlyInAnyOrderElementsOf(expectedProducts);
    }

    public void orderConfirmationIsDisplayed() {
        assertThat(checkoutCompletePage.title())
                .as("order confirmation page title")
                .isEqualTo("Checkout: Complete!");
        assertThat(checkoutCompletePage.confirmationHeaderText())
                .as("order confirmation message")
                .isEqualTo(TestData.message("order_confirmation"));
    }
}
